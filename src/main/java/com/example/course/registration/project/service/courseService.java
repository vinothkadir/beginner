package com.example.course.registration.project.service;
import com.example.course.registration.project.model.course;
import com.example.course.registration.project.repository.courseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class courseService {
    @Autowired
    courseRepository course_repo;

    public List<course> getCourses() {
        return course_repo.findAll();
    }

    public String addcourse(course course) {
        course_repo.save(course);
        return "Succesfully added";
    }

    public String addcourses(String courseid, String coursename, String trainer, int duration) {
        course newCourse = new course(courseid, coursename, trainer, duration);
        course_repo.save(newCourse);
        return "Successfully added";
    }

}
