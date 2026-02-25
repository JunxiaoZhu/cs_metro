package com.scaffold.springbootscaffold.entity;

import java.io.Serializable;
import java.util.Date;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import lombok.Data;
import org.springframework.data.geo.Point;

/**
 * 位置信息表实体类
 * @Author JunxiaoZhu
 * @Date 2026/2/25 10:10
 * @Description
 */
@Data
public class PositionInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键ID，自增
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 地址类型（0地铁站，1员工住址）
     */
    private Integer targetType;

    /**
     * 地铁站名称 或 员工工号
     */
    private String targetMessage;

    /**
     * 结构化地址信息
     */
    private String address;

    /**
     * 国家
     */
    private String country;

    /**
     * 省
     */
    private String province;

    /**
     * 城市
     */
    private String city;

    /**
     * 城市编码
     */
    private String citycode;

    /**
     * 区
     */
    private String district;

    /**
     * 街道
     */
    private String street;

    /**
     * 门牌
     */
    private String number;

    /**
     * 区域编码
     */
    private String adcode;

    /**
     * 坐标点（经度,纬度）
     * MySQL中的POINT类型在Java中可以使用自定义类型或String
     * 这里使用org.springframework.data.geo.Point需要特定配置
     */
    private Point location;

    /**
     * 匹配级别
     */
    private String level;

    /**
     * 创建时间
     */
    private Date createdAt;

    /**
     * 更新时间
     */
    private Date updatedAt;

    /**
     * 是否进行过格式化处理
     */
    private Integer isFormat;

}