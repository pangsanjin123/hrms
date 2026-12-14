package com.example.hrms.service;

import com.example.hrms.entity.Employee;
import com.example.hrms.mapper.EmployeeMapper;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * EmployeeService 单元测试
 * 只验证 Service 自身的调用与返回逻辑，Mapper 全部用 Mock 替身，不连接数据库。
 */
@ExtendWith(MockitoExtension.class)
class EmployeeServiceUnitTest {

    @Mock
    private EmployeeMapper employeeMapper;

    @InjectMocks
    private EmployeeService employeeService;

    private Employee buildEmployee() {
        Employee e = new Employee();
        e.setId(1);
        e.setName("张三");
        e.setGender("男");
        e.setAge(24);
        e.setPhone("13800138000");
        e.setAddress("深圳市龙岗区");
        return e;
    }

    @Test
    @DisplayName("1. 查询全部员工：返回 Mapper 查到的列表，条数一致")
    void findAll_shouldReturnList() {
        List<Employee> mockList = Arrays.asList(buildEmployee(), buildEmployee());
        when(employeeMapper.findAll()).thenReturn(mockList);

        List<Employee> result = employeeService.findAll();

        assertEquals(2, result.size());
        assertEquals("张三", result.get(0).getName());
        verify(employeeMapper, times(1)).findAll();
    }

    @Test
    @DisplayName("2. 按编号查询：员工存在，返回对应记录")
    void findById_whenExists_shouldReturnEmployee() {
        when(employeeMapper.findById(1)).thenReturn(buildEmployee());

        Employee result = employeeService.findById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
        assertEquals("13800138000", result.getPhone());
    }

    @Test
    @DisplayName("3. 按编号查询：员工不存在，返回 null")
    void findById_whenNotExists_shouldReturnNull() {
        when(employeeMapper.findById(99)).thenReturn(null);

        Employee result = employeeService.findById(99);

        assertNull(result);
        verify(employeeMapper).findById(99);
    }

    @Test
    @DisplayName("4. 新增员工：Mapper 插入成功，返回受影响行数 1")
    void add_shouldReturnAffectedRows() {
        when(employeeMapper.insert(any(Employee.class))).thenReturn(1);

        int rows = employeeService.add(buildEmployee());

        assertEquals(1, rows);
        verify(employeeMapper, times(1)).insert(any(Employee.class));
    }

    @Test
    @DisplayName("5. 修改员工：更新成功，返回受影响行数 1")
    void update_shouldReturnAffectedRows() {
        Employee e = buildEmployee();
        e.setAddress("深圳市南山区");
        when(employeeMapper.update(any(Employee.class))).thenReturn(1);

        int rows = employeeService.update(e);

        assertEquals(1, rows);
        verify(employeeMapper).update(any(Employee.class));
    }

    @Test
    @DisplayName("6. 删除员工：删除成功，返回受影响行数 1")
    void delete_shouldReturnAffectedRows() {
        when(employeeMapper.deleteById(1)).thenReturn(1);

        int rows = employeeService.delete(1);

        assertEquals(1, rows);
        verify(employeeMapper, times(1)).deleteById(1);
    }
}
