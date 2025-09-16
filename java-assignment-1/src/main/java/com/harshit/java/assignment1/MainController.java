package com.harshit.java.assignment1;

import com.harshit.java.assignment1.Employee;
import com.harshit.java.assignment1.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/")
public class MainController {

    @Autowired
    EmployeeService employeeService;

    // GET all employees
    @GetMapping
    public ResponseEntity<List<Employee>> getEmployees() {
        List<Employee> employees = employeeService.getEmployees();
        return ResponseEntity.ok(employees);
    }

    // GET by ID
    @GetMapping("/{id}")
    public ResponseEntity<?> getEmployee(@PathVariable int id) {
        Employee e = employeeService.findById(id);
        if (e == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Employee with ID: " + id + " not found");
        }
        return ResponseEntity.ok(e);
    }

    // POST - Create
    @PostMapping
    public ResponseEntity<?> createEmployee(@RequestBody(required = false) Employee employee) {
        if (employee == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Employee object cannot be null");
        }
        if(employeeService.findById(employee.getId()) != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Employee already exists");
        }
        employeeService.add(employee);
        return ResponseEntity.status(HttpStatus.CREATED).body(employee);
    }

    // PUT - Update full object
    @PutMapping("/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable int id, @RequestBody Employee employee) {
        try {
            employeeService.update(id, employee);
            return ResponseEntity.ok("Employee updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // PATCH - Partial update (same as PUT here)
    @PatchMapping("/{id}")
    public ResponseEntity<?> patchEmployee(@PathVariable int id, @RequestBody Employee employee) {
        try {
            employeeService.update(id, employee);
            return ResponseEntity.ok("Employee partially updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable int id) {
        try {
            employeeService.delete(id);
            return ResponseEntity.ok("Employee deleted successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}
