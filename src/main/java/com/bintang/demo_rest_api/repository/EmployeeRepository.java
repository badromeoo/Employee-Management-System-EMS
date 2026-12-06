package com.bintang.demo_rest_api.repository;
import com.bintang.demo_rest_api.entity.Employee;

public interface EmployeeRepository {

    Employee findById(Long id);

    void save(Employee employee);
    int delete (Long id);
}