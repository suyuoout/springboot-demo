package com.example.mapper;

import com.example.entity.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface UserMapper {

    // 注册
    @Insert("insert into user(username,password,nickname,role) " +
            "values(#{username},#{password},#{nickname},'user')")
    void register(User user);

    // 根据用户名查询
    @Select("select * from user where username = #{username}")
    User findByUsername(String username);

    // 登录
    @Select("select * from user where username = #{username} and password = #{password}")
    User login(User user);

}