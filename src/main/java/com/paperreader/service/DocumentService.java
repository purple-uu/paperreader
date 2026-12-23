package com.paperreader.service;

import com.paperreader.entity.Document;
import com.paperreader.vo.DocumentVO;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

public interface DocumentService {
    /** 上传 PDF，保存文件 + 写入元数据，返回视图对象 */
    DocumentVO upload(String title, MultipartFile file);

    /** 按 id 查询（不存在抛 404 业务异常） */
    Document getById(Long id);

    /** 查询全部 */
    List<Document> listAll();

    /** 删除：先删数据库记录，再删物理文件 */
    void delete(Long id);
}
