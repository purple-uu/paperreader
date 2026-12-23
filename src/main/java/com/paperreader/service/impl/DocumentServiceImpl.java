package com.paperreader.service.impl;

import com.paperreader.common.BusinessException;
import com.paperreader.entity.Document;
import com.paperreader.mapper.DocumentMapper;
import com.paperreader.service.DocumentService;
import com.paperreader.service.FileStorageService;
import com.paperreader.vo.DocumentVO;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class DocumentServiceImpl implements DocumentService {

    private final DocumentMapper documentMapper;
    private final FileStorageService fileStorageService;

    public DocumentServiceImpl(DocumentMapper documentMapper, FileStorageService fileStorageService) {
        this.documentMapper = documentMapper;
        this.fileStorageService = fileStorageService;
    }

    @Override
    public DocumentVO upload(String title, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new BusinessException(400, "请选择要上传的文件");
        }
        // 不信任浏览器传来的原始文件名：去掉路径前缀，只保留纯文件名
        String original = sanitizeFilename(file.getOriginalFilename());
        if (original == null || !original.toLowerCase().endsWith(".pdf")) {
            throw new BusinessException(400, "只支持上传 PDF 文件");
        }

        try {
            String storedName = fileStorageService.store(file);

            Document doc = new Document();
            doc.setTitle(title == null || title.isBlank() ? original : title.trim());
            doc.setOriginalFilename(original);
            doc.setFilePath(storedName);   // 存相对文件名，下载时再解析绝对路径
            doc.setFileSize(file.getSize());
            doc.setUserId(null);           // 实验四接入登录后再关联

            documentMapper.insert(doc);
            // 回查一次，拿到数据库填充的 create_time/update_time
            return DocumentVO.from(documentMapper.selectById(doc.getId()));
        } catch (IOException e) {
            throw new BusinessException(500, "文件保存失败");
        }
    }

    @Override
    public Document getById(Long id) {
        Document doc = documentMapper.selectById(id);
        if (doc == null) {
            throw new BusinessException(404, "文档不存在: id=" + id);
        }
        return doc;
    }

    @Override
    public List<Document> listAll() {
        return documentMapper.selectAll();
    }

    @Override
    public void delete(Long id) {
        Document doc = getById(id);
        documentMapper.deleteById(id);
        fileStorageService.delete(doc.getFilePath());  // 同时删物理文件
    }

    /** 去掉路径前缀，只保留文件名（防路径穿越/路径信息入库） */
    private String sanitizeFilename(String name) {
        if (name == null) {
            return null;
        }
        int idx = Math.max(name.lastIndexOf('/'), name.lastIndexOf('\\'));
        return idx >= 0 ? name.substring(idx + 1) : name;
    }
}
