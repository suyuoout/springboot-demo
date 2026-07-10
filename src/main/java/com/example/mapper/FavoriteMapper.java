package com.example.mapper;

import com.example.entity.Goods;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper
public interface FavoriteMapper {

    // 添加收藏
    @Insert("insert into favorite(user_id,goods_id) values(#{userId},#{goodsId})")
    void add(
            @Param("userId") Integer userId,
            @Param("goodsId") Integer goodsId
    );

    // 取消收藏
    @Delete("delete from favorite where user_id=#{userId} and goods_id=#{goodsId}")
    void delete(
            @Param("userId") Integer userId,
            @Param("goodsId") Integer goodsId
    );

    // 是否收藏
    @Select("select count(*) from favorite where user_id=#{userId} and goods_id=#{goodsId}")
    int isFavorite(
            @Param("userId") Integer userId,
            @Param("goodsId") Integer goodsId
    );

    // 我的收藏
    @Select("""
        select g.*
        from goods g,favorite f
        where g.id=f.goods_id
        and f.user_id=#{userId}
        order by f.id desc
    """)
    List<Goods> myFavorite(
            @Param("userId") Integer userId
    );
}