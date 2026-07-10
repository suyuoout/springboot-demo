package com.example.mapper;

import com.example.entity.Goods;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.util.List;

@Mapper
public interface GoodsMapper {
    @Select("select * from goods where title like concat('%',#{keyword},'%') order by id desc")
    List<Goods> search(String keyword);

    // 根据ID查询商品
    // 商品详情
    @Select("select * from goods where id = #{id}")
    Goods findById(Integer id);

    // 发布商品
    @Insert("insert into goods(title,description,price,image,user_id) " +
            "values(#{title},#{description},#{price},#{image},#{userId})")
    void insert(Goods goods);

    // 商品列表
    @Select("select * from goods order by id desc")
    List<Goods> list();

    // 根据用户ID查询我的商品
    @Select("select * from goods where user_id = #{userId} order by id desc")
    List<Goods> findByUserId(Integer userId);

    // 商品详情
    @Select("select * from goods where id = #{id}")
    Goods detail(Integer id);

    // 删除商品（只保留这一个，带注解）
    @Delete("delete from goods where id = #{id}")
    void deleteById(Integer id);

    // 修改商品
    @Update("update goods set " +
            "title=#{title}," +
            "description=#{description}," +
            "price=#{price}," +
            "image=#{image} " +
            "where id=#{id}")
    void update(Goods goods);
}