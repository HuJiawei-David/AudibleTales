// PostService.java
package org.example.springboot_1.service;

import org.example.springboot_1.entity.Post;
import org.example.springboot_1.exception.ServiceException;
import org.example.springboot_1.repository.PostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PostService {
    @Autowired
    private PostRepository postRepository;

    public List<Post> getAllPosts() {
        return postRepository.findAll();
    }

    public Post getPostById(String id) {
        return postRepository.findById(id)
                .orElseThrow(() -> new ServiceException("Post not found"));
    }

    // PostService.java
// PostService.java
    public Post deletePostById(String id) {
        try {
            // 检查帖子是否存在
            Post post = getPostById(id);
            if (post != null) {
                postRepository.deleteById(id); // 删除帖子
                return post; // 返回被删除的帖子信息
            } else {
                throw new ServiceException("帖子不存在");
            }
        } catch (Exception e) {
            throw new ServiceException("删除帖子失败：" + e.getMessage());
        }
    }
}
