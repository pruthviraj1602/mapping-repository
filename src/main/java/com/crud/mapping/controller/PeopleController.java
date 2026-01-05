package com.crud.mapping.controller;

import com.crud.mapping.entities.People;
import com.crud.mapping.entities.dto.AddCourse;
import com.crud.mapping.services.PeopleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/people")
public class PeopleController {

    @Autowired
    private PeopleService peopleService;


    @PostMapping("/create")
    public ResponseEntity<?> createPeople(@RequestBody People people) {
        People people1 = peopleService.createPeople(people);
        if (people1 != null) {
            return ResponseEntity.ok(people1);
        }
        return ResponseEntity.badRequest().build();
    }

    @PostMapping("/assign-course-to-people")
    public ResponseEntity<?> assignCourseToPeople(@RequestParam Long peopleId,
                                                  @RequestParam Long courseId) {
        return ResponseEntity.ok(peopleService.assignCourseToPeople(courseId , peopleId));
    }

    @PostMapping("/assign-multiple-courses")
    public ResponseEntity<?> assignCourses(@RequestBody AddCourse addCourse){
        return ResponseEntity.ok(peopleService.assignCoursesToPeople(addCourse));
    }
}
