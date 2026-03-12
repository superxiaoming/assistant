package com.knowledge.back.controller;

import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.knowledge.back.common.Result;
import com.knowledge.back.entity.Role;
import com.knowledge.back.entity.User;
import com.knowledge.back.repository.RoleRepository;
import com.knowledge.back.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepository;
    private final RoleRepository roleRepository;

    public UserController(UserRepository userRepository, RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public Result<PageInfo<User>> getUserList(
            @RequestParam(defaultValue = "1") Integer pageNum,
            @RequestParam(defaultValue = "10") Integer pageSize,
            @RequestParam(required = false) String keyword) {

        PageHelper.startPage(pageNum, pageSize);

        List<User> users;
        if (keyword != null && !keyword.isEmpty()) {
            users = userRepository.findAll();
        } else {
            users = userRepository.findByIsdeleteIsFalse();
        }

        PageInfo<User> pageInfo = new PageInfo<>(users);
        return Result.success(pageInfo);
    }

    @GetMapping("/all")
    public Result<List<User>> getAllUsers() {
        return Result.success(userRepository.findAll());
    }

    @GetMapping("/{id}")
    public Result<User> getUserById(@PathVariable String id) {
        return userRepository.findById(id)
                .map(Result::success)
                .orElse(Result.error(404, "用户不存在"));
    }

    @PostMapping
    public Result<User> createUser(@RequestBody User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            return Result.error("用户名已存在");
        }
        if (user.getRoleId() != null && !user.getRoleId().isEmpty()) {
            Role role = roleRepository.findById(user.getRoleId()).orElse(null);
            if (role != null) {
                List<Role> roles = new ArrayList<>();
                roles.add(role);
                user.setRoles(roles);
            }
        }
        return Result.success(userRepository.save(user));
    }

    @PutMapping("/{id}")
    public Result<User> updateUser(@PathVariable String id, @RequestBody User user) {
        User existingUser = userRepository.findById(id).orElse(null);
        if (existingUser == null) {
            return Result.error(404, "用户不存在");
        }
        existingUser.setEmail(user.getEmail());
        existingUser.setIphone(user.getIphone());
        existingUser.setEnable(user.getEnable());
        if (user.getRoleId() != null && !user.getRoleId().isEmpty()) {
            Role role = roleRepository.findById(user.getRoleId()).orElse(null);
            if (role != null) {
                List<Role> roles = new ArrayList<>();
                roles.add(role);
                existingUser.setRoles(roles);
            }
        }
        return Result.success(userRepository.save(existingUser));
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteUser(@PathVariable String id) {
        if (!userRepository.existsById(id)) {
            return Result.error(404, "用户不存在");
        }
        userRepository.deleteById(id);
        return Result.success();
    }
}
