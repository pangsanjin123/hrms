package com.example.hrms.mapper;

import com.example.hrms.entity.Employee;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface EmployeeMapper {
    List<Employee> findAll();
    Employee findById(Integer id);
    int insert(Employee employee);
    int update(Employee employee);
    int deleteById(Integer id);
}