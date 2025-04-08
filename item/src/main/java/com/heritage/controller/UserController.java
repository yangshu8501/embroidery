package com.heritage.controller;

import com.heritage.common.Result;
import com.heritage.entity.User;
import com.heritage.model.request.LoginRequest;
import com.heritage.service.UserService;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpSession;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor
//@CrossOrigin(origins = "*", allowCredentials = "true")  // 添加跨域支持
public class UserController {
    @Value("${jwt.secret}")
    private String jwtSecret;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    @PostMapping("/register")
    public Result<User> register(@RequestBody User user) {
        // 验证用户名是否已存在
        if (userService.getUserByUsername(user.getUsername()) != null) {
            return Result.error(400, "用户名已存在");
        }

        // 验证必填字段
        if (user.getUsername() == null || user.getUsername().trim().isEmpty()) {
            return Result.error(400, "用户名不能为空");
        }
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            return Result.error(400, "密码不能为空");
        }
        return Result.success(userService.register(user));
    }

    @PostMapping("/login")
    public Result<Map<String, Object>> login(@RequestBody LoginRequest loginRequest) {
        try {
            // 创建认证token
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());

            // 认证
            Authentication authentication = authenticationManager.authenticate(authToken);

            // 保存认证信息
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 获取用户信息
            User user = userService.getUserByUsernameRadio(loginRequest.getUsername(),loginRequest.getRadio());
            if (user == null){
                return Result.error(401, "用户角色错误！");
            }
            // 生成JWT token
            String token = Jwts.builder()
                    .setSubject(user.getUsername())
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000)) // 24小时过期
                    .signWith(SignatureAlgorithm.HS256, jwtSecret)
                    .compact();

            // 返回用户信息和token
            Map<String, Object> result = new HashMap<>();
            result.put("user", user);
            result.put("token", token);

            return Result.success(result);
        } catch (Exception e) {
            return Result.error(401, "用户名或密码错误");
        }
    }

    @GetMapping("/info")
    public Result<User> getUserInfo() {
        return Result.success(userService.getCurrentUser());
    }
}