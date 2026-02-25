package com.scaffold.springbootscaffold.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

//@Data
//@TableName("department")
public class Department {
    //@TableId(type = IdType.AUTO)
    private Integer id;
    private String name;
    private Integer parentId;
    private String coordinates;
    private String provinceCityArea;
    private String introduction;
    private String imageUrls;
    private List<Department> children = new ArrayList<>();
}