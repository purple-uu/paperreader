package com.paperreader.controller;

import com.paperreader.common.Result;
import com.paperreader.entity.User;
import com.paperreader.service.UserService;
import com.paperreader.vo.UserVO;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * 用户接口（实验二改造）：
 * 1. 返回值从 ResponseEntity<User> 统一改为 Result<UserVO>
 * 2. 用 UserVO 替代 User，响应不再携带 password 字段
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    // 单构造器：Spring 会自动注入，无需 @Autowired
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // 创建用户 POST /api/users
    @PostMapping
    public Result<UserVO> createUser(@RequestBody User user) {
        return Result.ok(UserVO.from(userService.createUser(user)));
    }

    // 查询单个 GET /api/users/{id}
    @GetMapping("/{id}")
    public Result<UserVO> getUser(@PathVariable Long id) {
        return Result.ok(UserVO.from(userService.getUserById(id)));
    }

    // 查询所有 GET /api/users
    @GetMapping
    public Result<List<UserVO>> getAllUsers() {
        List<UserVO> list = userService.getAllUsers().stream()
                .map(UserVO::from)
                .collect(Collectors.toList());
        return Result.ok(list);
    }

    // 更新 PUT /api/users/{id}
    @PutMapping("/{id}")
    public Result<UserVO> updateUser(@PathVariable Long id, @RequestBody User user) {
        user.setId(id);
        return Result.ok(UserVO.from(userService.updateUser(user)));
    }

    // 删除 DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return Result.ok();
    }
}
