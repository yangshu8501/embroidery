package com.heritage.controller.admin;

import com.baomidou.mybatisplus.core.metadata.IPage;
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

import javax.servlet.http.HttpServletRequest;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/admin/user")
@RequiredArgsConstructor
//@CrossOrigin(origins = "*", allowCredentials = "true")  // 添加跨域支持
public class AdminUserController {
    @Value("${jwt.secret}")
    private String jwtSecret;
    private final UserService userService;
    private final AuthenticationManager authenticationManager;

    // 获取用户列表
    @GetMapping("/list")
    public Result<Map<String, Object>> getUserList(
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "1") Integer page,
            @RequestParam(defaultValue = "10") Integer pageSize) {
        
        IPage<User> pageResult = userService.getUserList(keyword, page, pageSize);
        
        Map<String, Object> data = new HashMap<>();
        data.put("users", pageResult.getRecords());
        data.put("total", pageResult.getTotal());
        data.put("pages", pageResult.getPages());
        
        return Result.success(data);
    }

    // 获取用户详情
    @GetMapping("/{id}")
    public Result<User> getUserDetail(@PathVariable Long id) {
        User user = userService.getById(id);
        if (user == null) {
            return Result.error(404, "用户不存在");
        }
        // 出于安全考虑，清除密码字段
        user.setPassword(null);
        return Result.success(user);
    }

    // 更新用户信息
    @PutMapping("/{id}")
    public Result<?> updateUser(@PathVariable Long id, @RequestBody User user) {
        User existingUser = userService.getById(id);
        if (existingUser == null) {
            return Result.error(404, "用户不存在");
        }

        // 设置ID，防止前端传入错误ID
        user.setId(id);
        
        // 验证用户名是否重复
        if (!existingUser.getUsername().equals(user.getUsername()) && 
            userService.getUserByUsername(user.getUsername()) != null) {
            return Result.error(400, "用户名已存在");
        }

        // 如果密码为空，保持原密码不变
        if (user.getPassword() == null || user.getPassword().trim().isEmpty()) {
            user.setPassword(existingUser.getPassword());
        } else {
            // 如果提供了新密码，需要加密
            user.setPassword(userService.encryptPassword(user.getPassword()));
        }

        boolean success = userService.updateById(user);
        return success ? Result.success("更新成功") : Result.error(500, "更新失败");
    }

    // 删除用户
    @DeleteMapping("/{id}")
    public Result<?> deleteUser(@PathVariable Long id) {
        User user = userService.getById(id);
        if("admin".equals(user.getUsername())){
            return Result.error(2404, "admin用户不允许删除");
        }
        if (user == null) {
            return Result.error(404, "用户不存在");
        }

        // 不允许删除admin用户
        if ("admin".equals(user.getUsername())) {
            return Result.error(403, "不能删除管理员账号");
        }

        boolean success = userService.removeById(id);
        return success ? Result.success("删除成功") : Result.error(500, "删除失败");
    }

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
    public Result<Map<String, Object>> login(@RequestBody LoginRequest loginRequest,HttpServletRequest request) {
        try {
            //只允许admin用户登录管理端
            if(!"3".equals(loginRequest.getRadio()) && !"2".equals(loginRequest.getRadio())){
                return Result.error(401, "无权限登录");
            }
            // 创建认证token
            UsernamePasswordAuthenticationToken authToken =
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword());

            // 认证
            Authentication authentication = authenticationManager.authenticate(authToken);

            // 保存认证信息
            SecurityContextHolder.getContext().setAuthentication(authentication);

            // 获取用户信息
            User user = userService.getUserByUsernameRadio(loginRequest.getUsername(),loginRequest.getRadio());

            // 生成JWT token
            String token = Jwts.builder()
                    .setSubject(user.getUsername())
                    .setIssuedAt(new Date())
                    .setExpiration(new Date(System.currentTimeMillis() + 24 * 60 * 60 * 1000)) // 24小时过期
                    .signWith(SignatureAlgorithm.HS256, jwtSecret)
                    .compact();
            request.getSession().setAttribute("user", user);
            System.out.println("========");
            System.out.println(request.getSession().getAttribute("user"));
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