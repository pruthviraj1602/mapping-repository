package com.crud.mapping.repositories;

import com.crud.mapping.entities.People;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PeopleRepository extends JpaRepository<People , Long> {
}
