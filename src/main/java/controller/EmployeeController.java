package com.example.hrms.controller;

import com.example.hrms.entity.Employee;
import com.example.hrms.service.EmployeeService;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@RestController
@RequestMapping("/emp")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping("/list")
    public List<Employee> list(){
        return employeeService.findAll();
    }

    @GetMapping("/{id}")
    public Employee getById(@PathVariable Integer id){
        return employeeService.findById(id);
    }

    @PostMapping("/add")
    public String add(@RequestBody Employee employee){
        int rows = employeeService.add(employee);
        return rows>0?"新增成功":"新增失败";
    }

    @PutMapping("/update")
    public String update(@RequestBody Employee employee){
        int rows = employeeService.update(employee);
        return rows>0?"修改成功":"修改失败";
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Integer id){
        int rows = employeeService.delete(id);
        return rows>0?"删除成功":"删除失败";
    }
}