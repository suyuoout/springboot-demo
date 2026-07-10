package com.example.controller;

import com.example.entity.Goods;
import com.example.mapper.GoodsMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/goods")
public class GoodsController {

    @Autowired
    private GoodsMapper goodsMapper;

    // 发布商品
    @PostMapping("/add")
    public String add(@RequestBody Goods goods){
        goodsMapper.insert(goods);
        return "发布成功";
    }

    // 商品列表
    @GetMapping("/list")
    public List<Goods> list(){
        return goodsMapper.list();
    }

    // 商品详情
    @GetMapping("/detail/{id}")
    public Goods detail(@PathVariable Integer id){
        return goodsMapper.findById(id);
    }

    // ====================== 修复：类型改成 Integer ======================
    // 删除商品
    @DeleteMapping("/delete/{id}")
    public String delete(@PathVariable Integer id){

        goodsMapper.deleteById(id);

        return "删除成功";
    }

    // 修改商品
    @PutMapping("/update")
    public String update(@RequestBody Goods goods){
        goodsMapper.update(goods);
        return "修改成功";
    }

    // 我的商品
    @GetMapping("/my")
    public Object my(Integer userId){
        return goodsMapper.findByUserId(userId);
    }
    // 搜索商品
    @GetMapping("/search")
    public Object search(String keyword){

        return goodsMapper.search(keyword);
    }

    // ====================== 修复：删除了重复冲突的 GET /delete ======================

}