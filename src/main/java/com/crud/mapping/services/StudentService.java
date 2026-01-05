package com.crud.mapping.services;

import com.crud.mapping.entities.Student;

public interface StudentService {

    Student createStudent(Student student);

    Student getStudent(Long id);

    Student updateStudent(Student student);

    String deleteStudent(Long id);
}
