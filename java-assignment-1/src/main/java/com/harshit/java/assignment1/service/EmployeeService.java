package com.harshit.java.assignment1.service;

import com.harshit.java.assignment1.Employee;
import com.harshit.java.assignment1.rep.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private EmployeeRepo repo;

    @Autowired
    public void setRepo(EmployeeRepo repo) {
        this.repo = repo;
    }

    // CREATE
    public void  add(Employee e) {
         repo.save(e); // save() inserts new record
    }

    // UPDATE
    public void update(int id,Employee e) {
        if (repo.findById(id)!=null) {
            repo.deleteById(id);
             repo.save(e); // save() also updates if ID exists
        } else {
            throw new RuntimeException("Employee not found with ID: " + e.getId());
        }
    }

    // READ (all employees)
    public List<Employee> getEmployees() {
        return repo.findAll();
    }

    // READ (by ID)
    public Employee findById(int id) {
        return repo.findById(id);
    }

    // DELETE
    public void delete(int id) {
        if (repo.findById(id)!=null) {
            repo.deleteById(id);
        } else {
            throw new RuntimeException("Employee not found with ID: " + id);
        }
    }
}
