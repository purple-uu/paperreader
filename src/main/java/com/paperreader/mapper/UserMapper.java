package com.paperreader.mapper;

import com.paperreader.entity.User;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper  // 让 Spring 扫描到这个接口，自动生成实现类
public interface UserMapper {

    // 插入用户，useGeneratedKeys=true 表示插入后把自增主键回填到 user.id
    @Insert("INSERT INTO t_user (username, password, email) VALUES (#{username}, #{password}, #{email})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(User user);

    // 根据 ID 查询
    @Select("SELECT * FROM t_user WHERE id = #{id}")
    User selectById(Long id);

    // 根据用户名查询（用于登录/查重）
    @Select("SELECT * FROM t_user WHERE username = #{username}")
    User selectByUsername(String username);

    // 查询所有用户
    @Select("SELECT * FROM t_user")
    List<User> selectAll();

    // 更新用户（只更新 username、email，密码单独处理）
    @Update("UPDATE t_user SET username = #{username}, email = #{email} WHERE id = #{id}")
    int update(User user);

    // 删除用户
    @Delete("DELETE FROM t_user WHERE id = #{id}")
    int deleteById(Long id);
}

