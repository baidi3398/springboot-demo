package com.henry.demo.service.impl;

import com.henry.demo.mapper.UserMapper;
import com.henry.demo.model.User;
import com.henry.demo.service.UserService;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {

    private final UserMapper userMapper;

    public UserServiceImpl(UserMapper userMapper) {
        this.userMapper = userMapper;
    }

    @Override
    public User findUserById(Long id) {
        // 这里你想怎么查都行
        return userMapper.selectById(id);
    }
}
