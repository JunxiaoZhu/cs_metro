package com.scaffold.springbootscaffold.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.scaffold.springbootscaffold.entity.User;

public interface IUserService extends IService<User> {
    /**
     * 根据用户名查询用户
     * @param username 用户名
     * @return 用户信息
     */
    User getByUsername(String username);
} 