package com.paperreader.mapper;

// 1. 导入你自己写的实体类和 Mapper 接口（路径已根据你的项目补全）
import com.paperreader.entity.User;

// 2. 导入 Spring 的自动装配注解
import org.springframework.beans.factory.annotation.Autowired;

// 3. 导入 JUnit 5 和 Spring Boot 测试相关注解
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest  // 启动 Spring 容器，注入真实的 Bean
public class UserMapperTest {

    @Autowired
    private UserMapper userMapper;

    @Test
    public void testInsertAndSelect() {
        // 准备测试数据
        User user = new User();
        user.setUsername("junit_test_" + System.currentTimeMillis());  // 避免用户名重复
        user.setPassword("password123");
        user.setEmail("junit@test.com");

        // 插入
        int rows = userMapper.insert(user);
        assertEquals(1, rows);  // 应该影响 1 行
        assertNotNull(user.getId());  // 插入后 id 应该被回填

        // 查询
        User found = userMapper.selectById(user.getId());
        assertNotNull(found);
        assertEquals(user.getUsername(), found.getUsername());
        assertEquals("junit@test.com", found.getEmail());

        // 清理（可选，避免测试数据堆积）
        userMapper.deleteById(user.getId());
    }

    @Test
    public void testSelectByUsername() {
        String username = "find_by_name_" + System.currentTimeMillis();

        User user = new User();
        user.setUsername(username);
        user.setPassword("pwd");
        user.setEmail("find@test.com");
        userMapper.insert(user);

        User found = userMapper.selectByUsername(username);
        assertNotNull(found);
        assertEquals(username, found.getUsername());

        userMapper.deleteById(user.getId());
    }
}