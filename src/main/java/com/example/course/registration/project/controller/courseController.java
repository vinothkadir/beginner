package com.example.course.registration.project.controller;

import com.example.course.registration.project.model.course;
import com.example.course.registration.project.model.courseRegistory;
import com.example.course.registration.project.service.courseService;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class courseController {
    @Autowired
    courseService st_service;

    @GetMapping("/courses")
    public List<course> getCourses(){
        return st_service.getCourses();
    }
    @GetMapping("/csrf-token")
    public CsrfToken getcsrftoken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @PostMapping("/add/courses")
    public String addcourse(@RequestBody course course) {
        return st_service.addcourse(course);
    }
    @PostMapping("/params")
    public String addcourses(@RequestParam("courseid") String courseid, @RequestParam("coursename") String coursename,
                             @RequestParam("trainer") String trainer, @RequestParam("duration") int duration) {
        return st_service.addcourses(courseid, coursename, trainer, duration);
    }

}
