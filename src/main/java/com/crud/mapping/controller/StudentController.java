package com.crud.mapping.controller;

import com.crud.mapping.entities.Student;
import com.crud.mapping.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentService studentService;


    @PostMapping("/create")
    public ResponseEntity<?> createStudent(@RequestBody Student student) {
        Student student1 = studentService.createStudent(student);
        if (student1 != null) {
            return ResponseEntity.ok(student1);
        }
        return ResponseEntity.badRequest().build();
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Long id) {
        Student student = studentService.getStudent(id);
        if (student != null) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.badRequest().build();

    }

    @PutMapping("update")
    public ResponseEntity<Student> updateStudent(@RequestBody Student student) {
        Student student1 = studentService.getStudent(student.getId());
        if (student1 != null) {
            studentService.updateStudent(student);
        }

        return ResponseEntity.ok(student);

    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        String s = studentService.deleteStudent(id);
        if (s != null) {
            return ResponseEntity.ok(s);
        }
        return ResponseEntity.badRequest().build();
    }




}
