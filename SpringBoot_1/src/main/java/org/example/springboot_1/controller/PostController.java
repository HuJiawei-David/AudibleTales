// PostController.java
package org.example.springboot_1.controller;

import org.bson.types.ObjectId;
import org.example.springboot_1.common.AuthAccess;
import org.example.springboot_1.common.Result;
import org.example.springboot_1.entity.Post;
import org.example.springboot_1.exception.ServiceException;
import org.example.springboot_1.service.PostService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.mongodb.gridfs.GridFsResource;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import com.mongodb.client.gridfs.model.GridFSFile;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/posts")
public class PostController {
    @Autowired
    private PostService postService;

    @Autowired
    private GridFsTemplate gridFsTemplate;

    @GetMapping("/all")
    public Result getAllPosts() {
        List<Post> posts = postService.getAllPosts();
        return Result.success(posts);
    }

    @AuthAccess
    @GetMapping("/audio/{id}")
    public ResponseEntity<InputStreamResource> getAudioFile(@PathVariable String id) {
        try {
            Post post = postService.getPostById(id);
            String audioFileId = post.getAudioFileId();

            // 将 String 转换为 ObjectId
            ObjectId objectId = new ObjectId(audioFileId);

            GridFSFile file = gridFsTemplate.findOne(new Query(Criteria.where("_id").is(objectId)));

            if (file == null) {
                throw new ServiceException("Audio file not found");
            }

            GridFsResource resource = gridFsTemplate.getResource(file);

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType(resource.getContentType()))
                    .body(new InputStreamResource(resource.getInputStream()));
        } catch (IllegalArgumentException e) { // 捕获无效的 ObjectId 异常
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        } catch (ServiceException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
        }
    }

    // PostController.java
    @DeleteMapping("/audio/{id}")
    public Result deleteAudio(@PathVariable String id) {
        try {
            // 删除帖子和音频文件
            Post post = postService.getPostById(id);
            if (post == null || post.getAudioFileId() == null) {
                return Result.error("音频文件不存在或帖子不存在");
            }

            // 删除音频文件
            ObjectId audioFileId = new ObjectId(post.getAudioFileId());
            gridFsTemplate.delete(new Query(Criteria.where("_id").is(audioFileId)));

            // 删除帖子
            Post deletedPost = postService.deletePostById(id);

            return Result.success(deletedPost); // 返回被删除的帖子信息
        } catch (Exception e) {
            e.printStackTrace();
            return Result.error("删除音频失败：" + e.getMessage());
        }
    }
}
