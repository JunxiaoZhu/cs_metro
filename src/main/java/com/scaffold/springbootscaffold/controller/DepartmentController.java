package com.scaffold.springbootscaffold.controller;

import com.scaffold.springbootscaffold.entity.Department;
import com.scaffold.springbootscaffold.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;

    @GetMapping("/tree")
    public ResponseEntity<List<Department>> getDepartmentTree(@RequestParam(required = false) Integer id) {
        List<Department> departmentTree = departmentService.getDepartmentTree(id);
        return ResponseEntity.ok(departmentTree);
    }

    @GetMapping("/generate")
    public ResponseEntity<Boolean> generate() {
        departmentService.generateTestData();
        return ResponseEntity.ok(true);
    }

}