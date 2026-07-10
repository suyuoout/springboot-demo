package com.example.entity;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

@Data
public class Goods {

    private Integer id;

    private String title;

    private String description;

    private BigDecimal price;

    private String image;

    private Integer userId;

    private Date createTime;

}