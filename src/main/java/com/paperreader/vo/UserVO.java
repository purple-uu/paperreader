package com.paperreader.vo;

import com.paperreader.entity.User;
import lombok.Data;

import java.time.LocalDateTime;

/**
 * 用户视图对象：返回给前端时【不含 password】，避免敏感信息泄漏。
 * 实验一直接返回 User 实体，会把密码一起序列化出去；实验二用 VO 隔离。
 */
@Data
public class UserVO {
    private Long id;
    private String username;
    private String email;
    private LocalDateTime createTime;
    private LocalDateTime updateTime;

    /** 从实体转换，刻意不拷贝 password */
    public static UserVO from(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setEmail(user.getEmail());
        vo.setCreateTime(user.getCreateTime());
        vo.setUpdateTime(user.getUpdateTime());
        return vo;
    }
}
