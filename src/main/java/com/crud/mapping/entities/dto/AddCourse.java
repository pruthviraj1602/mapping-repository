package com.crud.mapping.entities.dto;

import lombok.Data;

import java.util.List;

@Data
public class AddCourse {

    private Long peopleId;

    private List<Long> courseIds;

    public Long getPeopleId() {
        return peopleId;
    }

    public void setPeopleId(Long peopleId) {
        this.peopleId = peopleId;
    }

    public List<Long> getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(List<Long> courseIds) {
        this.courseIds = courseIds;
    }
}
