package com.harshit.java.assignment1.rep;

import com.harshit.java.assignment1.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

@Repository
public class EmployeeRepo {

    private JdbcTemplate jdbc;

    @Autowired
    public void setJdbc(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    // RowMapper for Employee
    private final RowMapper<Employee> employeeRowMapper = new RowMapper<Employee>() {
        @Override
        public Employee mapRow(ResultSet rs, int rowNum) throws SQLException {
            Employee e = new Employee();
            e.setId(rs.getInt("id"));
            e.setName(rs.getString("name"));
            e.setSalary(rs.getInt("salary"));
            return e;
        }
    };

    // CREATE
    public void save(Employee e) {
        String sql = "INSERT INTO employee (id, name, salary) VALUES (?, ?, ?)";
        int rows = jdbc.update(sql, e.getId(), e.getName(), e.getSalary());
        System.out.println("Rows inserted: " + rows);
    }

    // UPDATE
    public void update(Employee e) {
        String sql = "UPDATE employee SET name = ?, salary = ? WHERE id = ?";
        int rows = jdbc.update(sql, e.getName(), e.getSalary(), e.getId());
        System.out.println("Rows updated: " + rows);
    }

    // READ all
    public List<Employee> findAll() {
        String sql = "SELECT * FROM employee";
        return jdbc.query(sql, employeeRowMapper);
    }

    // READ by ID
    public Employee findById(int id) {
        String sql = "SELECT * FROM employee WHERE id = ?";
        try {
            return jdbc.queryForObject(sql, employeeRowMapper, id);
        } catch (Exception e) {
            return null;
        }
    }

    // DELETE
    public boolean deleteById(int id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        int rows = jdbc.update(sql, id);
        return rows > 0;
    }
}
