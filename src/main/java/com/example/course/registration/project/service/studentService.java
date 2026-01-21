package com.example.course.registration.project.service;

import com.example.course.registration.project.model.courseRegistory;
import com.example.course.registration.project.repository.studentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class studentService {

    @Autowired
    studentRepository studentRepo;

    public List<courseRegistory> getstudents() {
        return studentRepo.findAll();
    }

    public String enrolledstudents(courseRegistory newStudents) {
        studentRepo.save(newStudents);
        return "SuccessFully added new student";
    }

    public String enrollnewstudent(String name, String emailid, String coursename) {
        studentRepo.save(new courseRegistory(name, emailid, coursename));
        return "SuccessFully added new student";
    }

    public String updateStudent(int id, String name, String emailid, String coursename) {
        studentRepo.updatebyid(id, name, emailid, coursename);
        return "SuccessFully Updated new student";
    }

    public String deleteStudents() {
        studentRepo.deleteAll();
        return "Deleted";
    }

    public String deleteStudentsrno(int rno) {
        studentRepo.deleteById(rno);
        return "Deleted";
    }
}
