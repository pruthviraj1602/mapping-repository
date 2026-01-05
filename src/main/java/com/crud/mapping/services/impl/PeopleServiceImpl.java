package com.crud.mapping.services.impl;

import com.crud.mapping.entities.Course;
import com.crud.mapping.entities.People;
import com.crud.mapping.entities.dto.AddCourse;
import com.crud.mapping.repositories.CourseRepository;
import com.crud.mapping.repositories.PeopleRepository;
import com.crud.mapping.services.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PeopleServiceImpl implements PeopleService {

    @Autowired
    private PeopleRepository peopleRepository;

    @Autowired
    private CourseRepository courseRepository;


    @Override
    public People createPeople(People people) {
        return peopleRepository.save(people);
    }

    @Override
    public People updatePeople(People people) {
        return peopleRepository.save(people);
    }

    @Override
    public People getPeopleById(Long id) {
        return peopleRepository.findById(id).get();
    }

    @Override
    public List<People> getAllPeople() {
        return peopleRepository.findAll();
    }


    @Override
    public String assignCourseToPeople(Long courseId, Long personId) {
        Optional<People> optionalPeople = peopleRepository.findById(personId);
        Optional<Course> optionalCourse = courseRepository.findById(courseId);

        if (optionalPeople.isPresent() && optionalCourse.isPresent()) {
            People people = optionalPeople.get();
            Course course = optionalCourse.get();

//            List<Course> courses = people.getCourses();
//            courses.add(course);

            people.getCourses().add(course);
            peopleRepository.save(people);
            courseRepository.save(course);
            return "Successfully assigned course to person " + people.getName();
        }

        return "Course not found or Something is wrong";
    }

    @Override
    public String assignCoursesToPeople(AddCourse addCourse) {
        Long peopleId = addCourse.getPeopleId();
        List<Long> courseIds = addCourse.getCourseIds();

        Optional<People> optionalPeople = peopleRepository.findById(peopleId);
        if (optionalPeople.isPresent()) {
            People people = optionalPeople.get();
            List<Course> courseList = courseRepository.findAllById(courseIds);
            people.getCourses().addAll(courseList);
            peopleRepository.save(people);
            courseRepository.saveAll(courseList);
            return "Successfully assigned courses to person " + people.getName();
        }
        return "Course not found or Something is wrong";
    }
}
