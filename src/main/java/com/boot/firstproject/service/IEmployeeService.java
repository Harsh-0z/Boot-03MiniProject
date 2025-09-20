package com.boot.firstproject.service;

import com.boot.firstproject.entity.Employee;

import java.util.List;

public interface IEmployeeService {

    List<Employee> getEmployeeByDesignation(String des1, String des2, String des3) throws Exception;
}
