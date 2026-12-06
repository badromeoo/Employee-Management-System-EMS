package com.bintang.demo_rest_api.service;
import org.springframework.stereotype.Service;

import com.bintang.demo_rest_api.entity.Employee;
import com.bintang.demo_rest_api.repository.EmployeeRepository;
@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    public Employee getEmployee(Long id) {
        return repository.findById(id);
    }

    @Override
    public void createEmployee(Employee employee) {
        repository.save(employee);
    }

    @Override 
    public int deleteEmployee(Long id){
        return repository.delete(id);
         
    }
}