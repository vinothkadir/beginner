package com.example.course.registration.project.repository;

import com.example.course.registration.project.model.course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface courseRepository extends JpaRepository<course, String> {

}
