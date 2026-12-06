package com.bintang.demo_rest_api.repository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.bintang.demo_rest_api.entity.Employee;

@Repository
public class EmployeeRepositoryImpl
        implements EmployeeRepository {

    private final JdbcTemplate jdbcTemplate;

    public EmployeeRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @Override
    public Employee findById(Long id) {

        String sql = """
            SELECT id, name, email ,salary
            FROM employees
            WHERE id = ?
        """;

        return jdbcTemplate.queryForObject(
            sql,
            (rs, rowNum) -> {
                Employee employee = new Employee();

                employee.setId(rs.getLong("id"));
                employee.setName(rs.getString("name"));
                employee.setEmail(rs.getString("email"));
                employee.setSalary(rs.getDouble("salary"));

                return employee;
            },
            id
        );
    }

    @Override
    public void save(Employee employee) {
        String sql = """
            INSERT INTO employees (name,email ,salary)
            VALUES (?, ?, ?)
        """;

        jdbcTemplate.update(
            sql,
            employee.getName(),
            employee.getEmail(),
            employee.getSalary()
        );
    }
     
    @Override
    public int delete(Long id){
        String sql = """
            DELETE FROM employees
            WHERE id = ?
        """;
       int affectedRows = jdbcTemplate.update(
        sql,id
        
        
    );
    return affectedRows;
        
    }
}