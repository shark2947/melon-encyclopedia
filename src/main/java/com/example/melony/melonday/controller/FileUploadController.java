package com.example.melony.melonday.controller;

import com.example.melony.melonday.common.Result;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.UUID;

@RestController
@RequestMapping("/api/upload")
public class FileUploadController {

    /** 上传文件存储根目录，由配置文件注入 */
    private final String uploadPath;

    public FileUploadController(@Value("${file.upload-path:uploads}") String uploadPath) {
        // 如果是相对路径，基于项目运行目录（user.dir）解析为绝对路径
        File pathFile = new File(uploadPath);
        if (pathFile.isAbsolute()) {
            this.uploadPath = pathFile.getPath();
        } else {
            this.uploadPath = Paths.get(System.getProperty("user.dir"), uploadPath).toString();
        }
    }

    @PostMapping("/image")
    public Result<String> uploadImage(@RequestParam("file") MultipartFile file) {
        if (file.isEmpty()) {
            return Result.error("文件不能为空");
        }

        // 校验文件类型
        String originalFilename = file.getOriginalFilename();
        if (originalFilename == null || !originalFilename.matches(".*\\.(jpg|jpeg|png|gif|webp)$")) {
            return Result.error("仅支持 JPG/PNG/GIF/WebP 格式的图片");
        }

        // 生成唯一文件名
        String ext = originalFilename.substring(originalFilename.lastIndexOf("."));
        String filename = UUID.randomUUID().toString() + ext;

        // 确保目录存在
        File dir = new File(uploadPath);
        if (!dir.exists() && !dir.mkdirs()) {
            return Result.error("上传目录创建失败，请检查权限: " + uploadPath);
        }

        try {
            file.transferTo(new File(dir, filename));
            String url = "/uploads/" + filename;
            return Result.success(url);
        } catch (IOException e) {
            return Result.error("上传失败: " + e.getMessage());
        }
    }
}
