package com.example.course.registration.project.controller;

import com.example.course.registration.project.model.courseRegistory;
import com.example.course.registration.project.service.studentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://127.0.0.1:5500")
public class studentController {

    @Autowired
    studentService st_service;

    @GetMapping("/enrolledstudents")
    public List<courseRegistory> enrolledstudents() {
        return st_service.getstudents();
    }

    @PostMapping("/registerstudent")
    public String enrollstudents(@RequestBody courseRegistory newStudents) {
        return st_service.enrolledstudents(newStudents);
    }

    @PostMapping("/registerNewstudent")
    public String enrollnewstudent(@RequestParam("name") String name, @RequestParam("emailid") String emailid,
                                   @RequestParam("coursename") String coursename) {
        return st_service.enrollnewstudent(name, emailid, coursename);
    }
    @PutMapping("/update_student")
    public String updateStudent(@RequestParam("id") int id, @RequestParam("name") String name,
                                @RequestParam("emailid") String emailid, @RequestParam("coursename") String coursename) {
        return st_service.updateStudent(id, name, emailid, coursename);
    }

    @DeleteMapping("/delete")
    public String deleteStudent() {
        return st_service.deleteStudents();
    }

    @DeleteMapping("/delete/{rno}")
    public String deleteStudentrno(@PathVariable("rno") int rno) {
        return st_service.deleteStudentsrno(rno);
    }
}
