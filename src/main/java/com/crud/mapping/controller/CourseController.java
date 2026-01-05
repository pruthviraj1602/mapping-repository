package com.crud.mapping.controller;

import com.crud.mapping.entities.Course;
import com.crud.mapping.services.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/course")
public class CourseController {

    @Autowired
    private CourseService courseService;

    @PostMapping("/create")
    public ResponseEntity<?> createCourse(@RequestBody Course course) {
        Course course1 = courseService.createCourse(course);
        if (course1 != null) {
            return ResponseEntity.ok(course1);
        }
        return ResponseEntity.badRequest().build();
    }
}
