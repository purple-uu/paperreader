package com.paperreader.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.UUID;

/**
 * 文件存储服务：PDF 存到本地目录（默认 uploads/）。
 * 用 UUID 重命名，避免「重名覆盖」和「文件名路径穿越」。
 */
@Service
public class FileStorageService {

    private final Path root;

    public FileStorageService(@Value("${app.upload-dir:uploads}") String uploadDir) {
        // 转绝对路径 + normalize，统一存储根目录
        this.root = Paths.get(uploadDir).toAbsolutePath().normalize();
    }

    /** 保存文件，返回存储后的文件名（相对 root） */
    public String store(MultipartFile file) throws IOException {
        String storedName = UUID.randomUUID().toString().replace("-", "") + ".pdf";
        Files.createDirectories(root);
        try (InputStream in = file.getInputStream()) {
            Files.copy(in, root.resolve(storedName), StandardCopyOption.REPLACE_EXISTING);
        }
        return storedName;
    }

    /** 根据存储文件名解析出绝对路径 */
    public Path resolve(String storedName) {
        return root.resolve(storedName).normalize();
    }

    /** 删除物理文件（失败不影响数据库删除，残留可后续清理） */
    public void delete(String storedName) {
        try {
            Files.deleteIfExists(resolve(storedName));
        } catch (IOException ignored) {
            // 忽略：数据库记录已删，物理文件残留不影响业务
        }
    }
}
