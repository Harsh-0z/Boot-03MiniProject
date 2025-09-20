package com.boot.firstproject;

import com.boot.firstproject.controller.EmployeeOperationController;
import com.boot.firstproject.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.List;

@SpringBootApplication
public class Boot03MiniProjectApplication {



    public static void main(String[] args) throws Exception {
      try(ConfigurableApplicationContext ctx=   SpringApplication.run(Boot03MiniProjectApplication.class, args)){

          EmployeeOperationController eoc = ctx.getBean("empController",EmployeeOperationController.class);


          List<Employee> empList = eoc.showEmployeeByDesignation("clerk","salesman","analyst");

          for(Employee e:empList){
              System.out.println(e.toString());
          }


      }



    }

}
