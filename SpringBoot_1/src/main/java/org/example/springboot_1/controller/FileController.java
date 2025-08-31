package org.example.springboot_1.controller;

import cn.hutool.core.io.FileUtil;
import org.example.springboot_1.common.AuthAccess;
import org.example.springboot_1.common.Result;
import org.example.springboot_1.exception.ServiceException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.mongodb.gridfs.GridFsTemplate;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@RestController
@RequestMapping("/file")
public class FileController {

    @Value("${ip:localhost}")
    String ip;

    @Value("${server.port}")
    String port;

    private static final String ROOT_PATH = System.getProperty("user.dir") + File.separator + "file";

    @Autowired
    private GridFsTemplate gridFsTemplate;

    @PostMapping("/upload")
    public Result upload(MultipartFile file) throws IOException {
        String originalFileName = file.getOriginalFilename();
        if (originalFileName == null || originalFileName.trim().isEmpty()) {
            throw new ServiceException("文件名不能为空");
        }

        // 正确获取文件名和扩展名
        String mainName = FileUtil.mainName(originalFileName);
        String extName = FileUtil.extName(originalFileName).toLowerCase();

        // 文件类型验证（仅允许图片格式）
        if (!("jpg".equals(extName) || "jpeg".equals(extName) || "png".equals(extName) || "gif".equals(extName))) {
            throw new ServiceException("仅支持上传jpg, jpeg, png, gif格式的图片");
        }

        if (!FileUtil.exist(ROOT_PATH)) { // 如果文件夹不存在，则创建
            FileUtil.mkdir(ROOT_PATH);
        }

        // 生成唯一文件名，避免文件名冲突
        String uniqueFileName = System.currentTimeMillis() + "_" + mainName + "." + extName;
        File saveFile = new File(ROOT_PATH + File.separator + uniqueFileName);
        file.transferTo(saveFile);

        // 拼接正确的下载 URL
        String url = "http://" + ip + ":" + port + "/file/download/" + uniqueFileName;
        return Result.success(url); // 返回文件的下载地址
    }

    @AuthAccess
    @GetMapping("/download/{fileName}")
    public void download(@PathVariable String fileName, HttpServletResponse response) throws IOException {
        String filePath = ROOT_PATH + File.separator + fileName;
        if (!FileUtil.exist(filePath)) {
            throw new ServiceException("文件不存在");
        }

        Path path = Paths.get(filePath);
        String mimeType = Files.probeContentType(path);
        if (mimeType == null) {
            mimeType = "application/octet-stream";
        }
        response.setContentType(mimeType);
        // 设置Content-Disposition以便浏览器正确处理
        response.setHeader("Content-Disposition", "inline; filename=\"" + fileName + "\"");

        byte[] bytes = FileUtil.readBytes(filePath);
        ServletOutputStream outputStream = response.getOutputStream();
        outputStream.write(bytes);
        outputStream.flush();
        outputStream.close();
    }
}
