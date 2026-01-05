package com.crud.mapping.services;

import com.crud.mapping.entities.Course;

import java.util.List;

public interface CourseService {

    Course createCourse(Course course);

    Course getCourseById(Long id);

    Course updateCourse(Course course);

    List<Course> getAllCourses();

    String deleteCourse(Long id);
}
