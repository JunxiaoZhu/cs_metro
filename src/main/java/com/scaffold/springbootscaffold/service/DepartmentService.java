package com.scaffold.springbootscaffold.service;

import cn.hutool.core.lang.tree.Tree;
import com.scaffold.springbootscaffold.entity.Department;

import java.util.List;

public interface DepartmentService {
    List<Department> getAllDepartments();

    List<Tree<String>> selectByHutool(Integer id);

    List<Department> getDepartmentTree(Integer id);

    Department getDepartmentById(Integer id);

    Boolean generateTestData();

    void deleteAll();
}