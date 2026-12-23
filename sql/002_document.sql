-- 实验二：文档元数据表
CREATE TABLE IF NOT EXISTS t_document (
    id BIGINT AUTO_INCREMENT PRIMARY KEY COMMENT '主键',
    title VARCHAR(255) NOT NULL COMMENT '文档标题',
    original_filename VARCHAR(255) NOT NULL COMMENT '原始文件名',
    file_path VARCHAR(500) NOT NULL COMMENT '存储的相对文件名（UUID 生成）',
    file_size BIGINT DEFAULT NULL COMMENT '文件大小(字节)',
    user_id BIGINT DEFAULT NULL COMMENT '所属用户，实验四接入登录后使用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP,
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    KEY idx_user_id (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='论文文档';
