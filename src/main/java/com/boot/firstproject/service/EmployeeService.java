package com.boot.firstproject.service;

import com.boot.firstproject.entity.Employee;
import com.boot.firstproject.repository.IEmployeeDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service("empService")
public class EmployeeService implements IEmployeeService{
    @Autowired
    private IEmployeeDao empDao;



    @Override
    public List<Employee> getEmployeeByDesignation(String des1, String des2, String des3) throws Exception{
        des1=des1.toUpperCase();
        des2=des2.toUpperCase();
        des3=des3.toUpperCase();

        List<Employee> list = empDao.getEmployeeByDesignation(des1, des2, des3);

        //calculate grossSalary and net Salary
        if(list.size()>0) {
            list.forEach(emp -> {
                emp.setGrossSalary(emp.getSalary() + (emp.getSalary() * 0.5));
                emp.setNetSalary(emp.getGrossSalary() - (emp.getGrossSalary() * 0.2));
            });
        }else{
            System.out.println("No record find ");
        }

        return list;

    }

}
