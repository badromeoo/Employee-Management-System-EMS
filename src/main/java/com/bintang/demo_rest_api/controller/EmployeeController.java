package com.bintang.demo_rest_api.controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bintang.demo_rest_api.entity.Employee;
import com.bintang.demo_rest_api.service.EmployeeService;
@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }
    @PostMapping
    public void createEmployee(@RequestBody Employee employee){
     service.createEmployee(employee);
}
    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable Long id) {
        Employee employee = service.getEmployee(id);
        if (service.getEmployee(id) != null){
        return employee;
        }else{

            return null;
        }
    }
     @GetMapping("/")
    public String helo(){
        String he = "hello";
        return he;
    }

    @DeleteMapping("/{id}")
    public String deleteEmloyee(@PathVariable Long id){
         int resultDelete = service.deleteEmployee(id);
    if (resultDelete !=0){

        return "Employee dengan id "+ id +" berhasil terhapus";
    }else{
        return "id tidak di temukan";
    }
        }
        
    
}