package com.boot.firstproject.repository;

import com.boot.firstproject.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Repository("empDao")
public class EmployeeDao implements IEmployeeDao {
    //TRY TO WRITE THE QUERY AT THE TOP OF THE CLASS.
    private static final String GET_EMPLOYEE_BY_DESIGNATION = "select empno,ename,job,sal from emp where job in(?,?,?) order by job";



    // DataSource interface for loose coupling if in future we have to change the data source
    @Autowired
    private DataSource ds;


    @Override
    public List<Employee> getEmployeeByDesignation(String desg1, String desg2, String desg3) throws Exception {
        System.out.println(ds.getClass().getName());
        List<Employee> empList = null;
        //get pooled jdbc connection
        try(Connection connection = ds.getConnection();

            //create PreparedStatement object .
             PreparedStatement preparedStatement = connection.prepareStatement(GET_EMPLOYEE_BY_DESIGNATION);
        ) {

            preparedStatement.setString(1, desg1);
            preparedStatement.setString(2, desg2);
            preparedStatement.setString(3, desg3);


            //execute the select query and get the result set object.
            //for nested try and common try we can write the common catch block.
            try(ResultSet resultSet = preparedStatement.executeQuery()) {

                //copy the records of ResultSet object to List collection as java bean class object.
                empList = new ArrayList<>();
                while(resultSet.next()) {
                    Employee emp = new Employee();
                    emp.setEno(resultSet.getInt(1));
                    emp.setEname(resultSet.getString(2));
                    emp.setDesg(resultSet.getString(3));
                    emp.setSalary(resultSet.getDouble(4));

                    empList.add(emp);

                }

            }


        }catch(SQLException e){//for handling known exception
            throw e;//rethrowing for exception propagation
        }catch(Exception e){//for handling unknown exception .
            throw e;//rethrowing for exception propagation
        }


        return empList;
    }
}
