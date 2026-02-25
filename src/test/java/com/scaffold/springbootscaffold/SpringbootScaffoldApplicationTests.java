package com.scaffold.springbootscaffold;

import com.scaffold.springbootscaffold.service.DepartmentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class SpringbootScaffoldApplicationTests {

    @Autowired
    private DepartmentService departmentService;

    @Test
    public void testGenerateTestData() {
        departmentService.generateTestData();
    }

    @Test
    public void testGetAllDepartments() {
//        System.out.println(departmentService.getAllDepartments());
        departmentService.selectByHutool(0);
    }

    @Test
    public void testGetDepartmentById() {
        System.out.println(departmentService.getDepartmentById(1));
    }
}