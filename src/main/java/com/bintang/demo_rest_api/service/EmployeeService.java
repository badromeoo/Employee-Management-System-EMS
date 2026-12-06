package com.bintang.demo_rest_api.service;
import com.bintang.demo_rest_api.entity.Employee;
public interface EmployeeService {

    Employee getEmployee(Long id);

    void createEmployee(Employee employee);

    int deleteEmployee(Long id);

}