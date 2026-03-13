package com.neil.cursortestspringboot.controller;

import com.neil.cursortestspringboot.model.User;
import com.neil.cursortestspringboot.util.JwtUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@Slf4j
public class AuthController {
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        // 模拟数据库校验
        if ("admin".equals(user.getUsername()) && "123456".equals(user.getPassword())) {
            String token = JwtUtil.generateToken(user.getUsername());
            log.info("用户 {} 登录成功，生成 token：{}", user.getUsername(), token);
            return ResponseEntity.ok().body(token);
        }
        return ResponseEntity.status(401).body("用户名或密码错误");
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(@RequestHeader("Authorization") String authHeader) {
        try {
            String token = authHeader.replace("Bearer ", "");
            String username = JwtUtil.validateToken(token);
            log.info("当前用户：{}", username);
            return ResponseEntity.ok().body("Hello " + username);
        } catch (Exception e) {
            return ResponseEntity.status(401).body("无效 token");
        }
    }

    @GetMapping("/test")
    public String test() {
        return "Token验证通过！你可以访问这个接口";
    }
}
