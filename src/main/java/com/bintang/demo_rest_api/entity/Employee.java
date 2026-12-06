package com.bintang.demo_rest_api.entity;
public class Employee {

    private Long id;
    private String name;
    private Double salary;
    private String email;

    // Constructor, getter, setter
    public void setId(long id){
        this.id = id;
    }
    public long getId (){
        return this.id;
    }
    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return this.name;
    }
    public void setSalary(Double salary){
        this.salary = salary;
    }
    public Double getSalary(){
        return this.salary;
    }
    public void setEmail (String email){
    this.email = email;
    }
    public String getEmail(){
    return this.email;
    }
}