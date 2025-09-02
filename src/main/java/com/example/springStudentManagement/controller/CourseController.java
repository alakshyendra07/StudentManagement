package com.example.springStudentManagement.controller;


import com.example.springStudentManagement.model.Course;
import com.example.springStudentManagement.repo.CourseRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/course")
public class CourseController {
    
    @Autowired
    private CourseRepo courseRepo;
    
    @PostMapping("/add")
    public Course addCourse(@RequestBody Course course){
        return courseRepo.save(course);
    }
    
    @GetMapping("/findAll")
    public List<Course> getAllCourses(){
        return courseRepo.findAll();
    }
}














