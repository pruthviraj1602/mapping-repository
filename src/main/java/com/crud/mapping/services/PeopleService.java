package com.crud.mapping.services;

import com.crud.mapping.entities.People;
import com.crud.mapping.entities.dto.AddCourse;

import java.util.List;

public interface PeopleService {

    People createPeople(People people);

    People updatePeople(People people);

    People getPeopleById(Long id);

    List<People> getAllPeople();

    String assignCourseToPeople(Long courseId, Long personId);

    String assignCoursesToPeople(AddCourse addCourse);
}
