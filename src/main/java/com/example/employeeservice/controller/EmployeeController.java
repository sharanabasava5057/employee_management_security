package com.example.employeeservice.controller;

import com.example.employeeservice.model.Employee;
import com.example.employeeservice.repository.EmployeeRepository;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private EmployeeRepository repo;

    @GetMapping
    public List<Employee> all(){ return repo.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> get(@PathVariable Long id){
        return repo.findById(id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Employee create(@RequestBody Employee e){ return repo.save(e); }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> update(@PathVariable Long id, @RequestBody Employee e){
        return repo.findById(id).map(existing -> {
            existing.setName(e.getName());
            existing.setDepartment(e.getDepartment());
            existing.setPosition(e.getPosition());
            existing.setSalary(e.getSalary());
            repo.save(existing);
            return ResponseEntity.ok(existing);
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        return repo.findById(id).map(existing -> { repo.deleteById(id); return ResponseEntity.ok().build(); })
                .orElse(ResponseEntity.notFound().build());
    }
}
