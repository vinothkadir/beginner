package com.example.course.registration.project.repository;

import com.example.course.registration.project.model.courseRegistory;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestParam;

@Repository
public interface studentRepository extends JpaRepository<courseRegistory, Integer> {

    @Modifying // to indicate a DML operation
    @Transactional //  for proper transaction management during updates
    @Query(value = "UPDATE course_registory SET name = ?2, emailid = ?3, coursename = ?4 where id = ?1",
            nativeQuery = true)
    void updatebyid(@RequestParam("id") int id,  @RequestParam("name") String name,
                    @RequestParam("emailid") String emailid, @RequestParam("coursename") String coursename);

}
