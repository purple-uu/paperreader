package com.paperreader.controller;

import com.paperreader.common.BusinessException;
import com.paperreader.common.Result;
import com.paperreader.entity.Document;
import com.paperreader.service.DocumentService;
import com.paperreader.service.FileStorageService;
import com.paperreader.vo.DocumentVO;
import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.stream.Collectors;

/**
 * 文档接口（实验二新增）：PDF 上传 / 列表 / 删除 / 下载
 */
@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;
    private final FileStorageService fileStorageService;

    public DocumentController(DocumentService documentService, FileStorageService fileStorageService) {
        this.documentService = documentService;
        this.fileStorageService = fileStorageService;
    }

    // 上传 PDF：POST /api/documents  (multipart/form-data: file 必填, title 可选)
    @PostMapping
    public Result<DocumentVO> upload(@RequestParam("file") MultipartFile file,
                                     @RequestParam(value = "title", required = false) String title) {
        return Result.ok(documentService.upload(title, file));
    }

    // 列表：GET /api/documents
    @GetMapping
    public Result<List<DocumentVO>> list() {
        List<DocumentVO> list = documentService.listAll().stream()
                .map(DocumentVO::from)
                .collect(Collectors.toList());
        return Result.ok(list);
    }

    // 删除：DELETE /api/documents/{id}
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        documentService.delete(id);
        return Result.ok();
    }

    // 下载：GET /api/documents/{id}/download
    @GetMapping("/{id}/download")
    public ResponseEntity<Resource> download(@PathVariable Long id) {
        Document doc = documentService.getById(id);
        Resource resource = new FileSystemResource(fileStorageService.resolve(doc.getFilePath()));
        if (!resource.exists()) {
            throw new BusinessException(404, "文件不存在");
        }
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION,
                        ContentDisposition.attachment()
                                .filename(doc.getOriginalFilename(), StandardCharsets.UTF_8)
                                .build()
                                .toString())
                .contentType(MediaType.APPLICATION_PDF)
                .body(resource);
    }
}
