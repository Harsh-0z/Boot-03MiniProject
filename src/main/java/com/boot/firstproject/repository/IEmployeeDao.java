package com.boot.firstproject.repository;

import com.boot.firstproject.entity.Employee;

import java.util.List;

public interface IEmployeeDao {
    public List<Employee> getEmployeeByDesignation(String desg1, String desg2, String desg3) throws Exception;
}
