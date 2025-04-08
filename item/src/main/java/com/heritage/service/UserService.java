package com.heritage.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.heritage.entity.User;

public interface UserService extends IService<User> {
    User register(User user);
    String login(User user);
    User getCurrentUser();
    User getUserByUsername(String username);
    User getUserByUsernameRadio(String username,String radio);

    // 获取用户列表（支持搜索）
    IPage<User> getUserList(String keyword, Integer page, Integer pageSize);
    
    // 加密密码
    String encryptPassword(String password);
}