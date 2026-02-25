package com.scaffold.springbootscaffold.entity;

import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.io.Serializable;

/**
 * (Customer)实体类
 *
 * @author makejava
 * @since 2025-05-15 10:43:14
 */
//@Data
public class Customer implements Serializable {
    private static final long serialVersionUID = 412577882702656368L;

    private Integer id;

    private String name;


    public void setId(Integer id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

}

