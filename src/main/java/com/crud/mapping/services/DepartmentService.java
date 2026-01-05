package com.crud.mapping.services;

import com.crud.mapping.entities.Department;
import com.crud.mapping.entities.Student;

import java.util.List;

public interface DepartmentService {

    Department create(Department department);

    Department getDepartment(Long id);

    List<Student> getStudnetByDepartment(Long id);

    Department update( Department department);
}
