package com.scaffold.springbootscaffold.controller;

import com.scaffold.springbootscaffold.entity.Customer;
import com.scaffold.springbootscaffold.service.CustomerService;
import io.lettuce.core.dynamic.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

/**
 * (Customer)表控制层
 *
 * @author makejava
 * @since 2025-05-15 10:43:14
 */
@RestController
@RequestMapping("customer")
public class CustomerController {
    /**
     * 服务对象
     */
    @Resource
    private CustomerService customerService;

    /**
     * 分页查询
     *
     * @param customer    筛选条件
     * @param pageRequest 分页对象
     * @return 查询结果
     */
    @GetMapping("queryByPage")
    public List<Customer> queryByPage(Integer id, String name,Integer page,Integer size) {
        Customer customer = new Customer();
        customer.setId(id);
        customer.setName(name);
        PageRequest pageRequest = PageRequest.of(page, size);
        return this.customerService.queryByPage(customer, pageRequest);
    }

    /**
     * 通过主键查询单条数据
     *
     * @param id 主键
     * @return 单条数据
     */
    @GetMapping("{id}")
    public ResponseEntity<Customer> queryById(@PathVariable("id") Integer id) {
        return ResponseEntity.ok(this.customerService.queryById(id));
    }

    /**
     * 新增数据
     *
     * @param customer 实体
     * @return 新增结果
     */
    @PostMapping("add")
    public ResponseEntity<Customer> add(@RequestBody Customer customer) {
        return ResponseEntity.ok(this.customerService.insert(customer));
    }
    /**
     * 编辑数据
     *
     * @param customer 实体
     * @return 编辑结果
     */
    @PutMapping("edit")
    public ResponseEntity<Customer> edit(@RequestBody Customer customer) {
        return ResponseEntity.ok(this.customerService.update(customer));
    }

    /**
     * 删除数据
     *
     * @param id 主键
     * @return 删除是否成功
     */
    @DeleteMapping("deleteById")
    public ResponseEntity<Boolean> deleteById(Integer id) {
        return ResponseEntity.ok(this.customerService.deleteById(id));
    }

}

