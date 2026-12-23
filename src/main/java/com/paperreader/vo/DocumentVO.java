package com.paperreader.vo;

import com.paperreader.entity.Document;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 文档视图对象：不暴露 filePath（内部存储路径），前端拿 id 走下载接口即可
 */
@Data
public class DocumentVO {
    private Long id;
    private String title;
    private String originalFilename;
    private Long fileSize;
    private Long userId;
    private LocalDateTime createTime;

    public static DocumentVO from(Document d) {
        DocumentVO vo = new DocumentVO();
        vo.setId(d.getId());
        vo.setTitle(d.getTitle());
        vo.setOriginalFilename(d.getOriginalFilename());
        vo.setFileSize(d.getFileSize());
        vo.setUserId(d.getUserId());
        vo.setCreateTime(d.getCreateTime());
        return vo;
    }
}
