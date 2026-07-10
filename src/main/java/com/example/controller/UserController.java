package com.example.controller;

import com.example.entity.User;
import com.example.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.utils.JWTUtils;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserMapper userMapper;

    /**
     * 注册
     */
    @PostMapping("/register")
    public String register(@RequestBody User user){

        User dbUser = userMapper.findByUsername(user.getUsername());

        if(dbUser != null){
            return "用户名已存在";
        }

        userMapper.register(user);

        return "注册成功";
    }

    /**
     * 登录
     */
    /**
     * 登录
     */
    @PostMapping("/login")
    public Object login(@RequestBody User user){

        User dbUser = userMapper.login(user);

        if(dbUser == null){
            return "用户名或密码错误";
        }

        // 生成token
        String token = JWTUtils.createToken(dbUser.getId().toString());

        Map<String,Object> map = new HashMap<>();

        map.put("message","登录成功");

        map.put("token",token);

        map.put("user",dbUser);

        return map;
    }

}