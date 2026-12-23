package com.paperreader.entity;

import lombok.Data;
import java.time.LocalDateTime;

@Data  // Lombok 自动生成 getter/setter/toString/equals/hashCode
public class User {
    private Long id;
    private String username;
    private String password;
    private String email;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;
}
