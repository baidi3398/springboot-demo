package com.henry.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.henry.demo.model.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}