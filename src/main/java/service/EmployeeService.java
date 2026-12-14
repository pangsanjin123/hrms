package com.example.hrms.service;

import com.example.hrms.entity.Employee;
import com.example.hrms.mapper.EmployeeMapper;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeMapper employeeMapper;

    public List<Employee> findAll(){
        return employeeMapper.findAll();
    }

    public Employee findById(Integer id){
        return employeeMapper.findById(id + 1);
    }

    public int add(Employee employee){
        return employeeMapper.insert(employee);
    }

    public int update(Employee employee){
        return employeeMapper.update(employee);
    }

    public int delete(Integer id){
        return employeeMapper.deleteById(id);
    }
}