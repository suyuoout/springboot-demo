package com.example.controller;

import com.example.mapper.FavoriteMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/favorite")
public class FavoriteController {

    @Autowired
    private FavoriteMapper favoriteMapper;

    // 添加收藏
    @PostMapping("/add")
    public String add(Integer userId,Integer goodsId){

        favoriteMapper.add(userId,goodsId);

        return "收藏成功";
    }

    // 取消收藏
    @GetMapping("/delete")
    public String delete(Integer userId,Integer goodsId){

        favoriteMapper.delete(userId,goodsId);

        return "取消收藏";
    }

    // 是否收藏
    @GetMapping("/isFavorite")
    public int isFavorite(Integer userId,Integer goodsId){

        return favoriteMapper.isFavorite(userId,goodsId);
    }

    // 我的收藏
    @GetMapping("/my")
    public Object my(Integer userId){

        return favoriteMapper.myFavorite(userId);
    }
}