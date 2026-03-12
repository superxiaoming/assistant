package com.knowledge.back.controller;

import com.knowledge.back.common.Result;
import com.knowledge.back.entity.User;
import com.knowledge.back.repository.UserRepository;
import com.knowledge.back.service.TokenService;
import com.knowledge.back.util.JwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final TokenService tokenService;

    public AuthController(UserRepository userRepository, JwtUtil jwtUtil, TokenService tokenService) {
        this.userRepository = userRepository;
        this.jwtUtil = jwtUtil;
        this.tokenService = tokenService;
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElse(null);

        if (user == null) {
            return Result.error(401, "用户名或密码错误");
        }

        if (!user.getPassword().equals(request.getPassword())) {
            return Result.error(401, "用户名或密码错误");
        }

        if (!user.getEnable()) {
            return Result.error(401, "账号已被禁用");
        }

        if (user.getIsdelete()) {
            return Result.error(401, "账号已被删除");
        }

        String token = jwtUtil.generateToken(user.getId(), user.getUsername());
        tokenService.saveToken(token, user.getId());

        Map<String, Object> data = new HashMap<>();
        data.put("token", token);
        data.put("userId", user.getId());
        data.put("username", user.getUsername());
        data.put("email", user.getEmail());

        return Result.success(data);
    }

    @PostMapping("/logout")
    public Result<Void> logout(@RequestHeader("Authorization") String authHeader) {
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            try {
                String userId = jwtUtil.getUserIdFromToken(token);
                tokenService.deleteToken(userId);
            } catch (Exception e) {
            }
        }
        return Result.success();
    }

    @GetMapping("/info")
    public Result<User> getUserInfo(@RequestHeader("Authorization") String authHeader) {
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            return Result.error(401, "未登录");
        }

        String token = authHeader.substring(7);
        try {
            String userId = jwtUtil.getUserIdFromToken(token);
            if (!tokenService.validateToken(token, userId)) {
                return Result.error(401, "Token已过期");
            }
            return userRepository.findById(userId)
                    .map(Result::success)
                    .orElse(Result.error(404, "用户不存在"));
        } catch (Exception e) {
            return Result.error(401, "无效的Token");
        }
    }
}

class LoginRequest {
    private String username;
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
