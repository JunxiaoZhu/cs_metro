package com.scaffold.springbootscaffold.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.scaffold.springbootscaffold.entity.Department;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

//@Mapper
public interface DepartmentMapper {
    //@Select("SELECT * FROM department")
    List<Department> findAll();

    //@Select("SELECT * FROM department WHERE parent_id = #{parentId}")
    List<Department> findAllByParentId(Long parentId);

    //@Select("SELECT * FROM department WHERE id = #{id}")
    Department findById(Integer id);

    //@Select("SELECT * FROM department WHERE id = #{id}")
    Department selectById(Integer id);

    //@Delete("DELETE FROM department")
    void deleteAll();

    //@Select("INSERT INTO department (id,name, parent_id, coordinates, province_city_area, introduction, image_urls) VALUES (#{id},#{name}, #{parentId}, #{coordinates}, #{provinceCityArea}, #{introduction}, #{imageUrls})")
    Department insert(Department department);
}