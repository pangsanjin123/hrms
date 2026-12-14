package com.example.hrms.entity;

import lombok.Data;

@Data
public class Employee {
    private Integer id;
    private String name;
    private String gender;
    private Integer age;
    private String phone;
    private String address;
}