package com.boot.firstproject.controller;

import com.boot.firstproject.entity.Employee;
import com.boot.firstproject.service.IEmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import java.util.List;

@Controller("empController")
public class EmployeeOperationController {
    IEmployeeService employeeService;

    @Autowired
    public void setEmployeeService(IEmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    public List<Employee> showEmployeeByDesignation(String des1,String des2,String des3) throws Exception{
            return employeeService.getEmployeeByDesignation(des1,des2,des3);
    }



}
