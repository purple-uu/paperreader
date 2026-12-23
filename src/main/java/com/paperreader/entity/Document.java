package com.paperreader.entity;

import lombok.Data;

import java.time.LocalDateTime;

/**
 * 文档元数据，对应表 t_document（实验二新增）
 */
@Data
public class Document {
    private Long id;
    private String title;
    private String originalFilename;   // 原始文件名（含 .pdf 后缀）
    private String filePath;           // 存储的相对文件名（UUID 生成）
    private Long fileSize;             // 文件大小（字节）
    private Long userId;               // 所属用户，实验四接入登录后使用
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
