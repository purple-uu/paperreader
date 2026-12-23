package com.paperreader.service.impl;

import com.paperreader.common.BusinessException;
import com.paperreader.entity.User;
import com.paperreader.mapper.UserMapper;
import com.paperreader.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    // 单构造器注入（比字段注入更好测试）
    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User createUser(User user) {
        // 实验二新增：手动参数校验 + 查重，失败抛业务异常，交给全局异常处理器转成 Result
        if (user.getUsername() == null || user.getUsername().isBlank()) {
            throw new BusinessException(400, "用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().isBlank()) {
            throw new BusinessException(400, "密码不能为空");
        }
        if (userMapper.selectByUsername(user.getUsername()) != null) {
            throw new BusinessException(400, "用户名已存在: " + user.getUsername());
        }
        userMapper.insert(user);
        // 回查一次：拿到数据库自动填充的 create_time / update_time（@Insert 不会回填默认值）
        return userMapper.selectById(user.getId());
    }

    @Override
    public User getUserById(Long id) {
        User user = userMapper.selectById(id);
        if (user == null) {
            throw new BusinessException(404, "用户不存在: id=" + id);
        }
        return user;
    }

    @Override
    public User getUserByUsername(String username) {
        return userMapper.selectByUsername(username);
    }

    @Override
    public List<User> getAllUsers() {
        return userMapper.selectAll();
    }

    @Override
    public User updateUser(User user) {
        int rows = userMapper.update(user);
        if (rows == 0) {
            throw new BusinessException(404, "用户不存在: id=" + user.getId());
        }
        return userMapper.selectById(user.getId());
    }

    @Override
    public void deleteUser(Long id) {
        int rows = userMapper.deleteById(id);
        if (rows == 0) {
            throw new BusinessException(404, "用户不存在: id=" + id);
        }
    }
}
