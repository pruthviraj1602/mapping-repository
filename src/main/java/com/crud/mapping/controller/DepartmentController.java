package com.crud.mapping.controller;

import com.crud.mapping.entities.Department;
import com.crud.mapping.entities.Student;
import com.crud.mapping.services.DepartmentService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {

    @Autowired
    private DepartmentService departmentService;


    @PostMapping("/create")
    public ResponseEntity<?> createDepartment(@RequestBody Department department) {
        Department department1 = departmentService.create(department);
        if (department1 != null) {
            return ResponseEntity.ok(department1);
        }
        return ResponseEntity.badRequest().build();
    }


    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getDepartmentById(@PathVariable Long id) {
        Department department = departmentService.getDepartment(id);
        if (department != null) {
            return ResponseEntity.ok(department);
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/get-department-studnets/{id}")
    public ResponseEntity<?> getDepartmentStudents(@PathVariable Long id) {
        List<Student> studnetByDepartment = departmentService.getStudnetByDepartment(id);
        if (studnetByDepartment != null) {
            return ResponseEntity.ok(studnetByDepartment);
        }
        return ResponseEntity.badRequest().build();
    }


    @PutMapping("update")
    public ResponseEntity<?> updateDepartment(@RequestBody Department department) {
        Department department1 = departmentService.update(department);
        if (department1 != null) {
            return ResponseEntity.ok(department1);
        }
        return ResponseEntity.badRequest().build();
    }
}
