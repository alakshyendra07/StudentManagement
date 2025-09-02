
package com.example.springStudentManagement.controller;

import com.example.springStudentManagement.dto.StudentRequest;
import com.example.springStudentManagement.model.Student;
import com.example.springStudentManagement.service.StudentService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {
    
    @Autowired
    private StudentService service;
    
    @PostMapping("/add")
    public ResponseEntity<Student> saveStudent(@RequestBody StudentRequest studentRequest){
        return new ResponseEntity<>(service.saveStudent(studentRequest), HttpStatus.CREATED);
    }
    
    @GetMapping("findAll")
    public ResponseEntity<List<Student>> getAllStudent(){
        
        return ResponseEntity.ok(service.getAllStudents());
        
    }
    
    @GetMapping("keyword/{keyword}")
    public List<Student> searchByKeyword(@PathVariable("keyword") String keyword){
        return service.searchByKeyword(keyword);
    }
    @GetMapping("{rollNo}")
    public Student getStudent(@PathVariable("rollNo") int rollNo){
        return service.getStudent(rollNo);
    }
    
    @PutMapping("update/{rollNo}")
    public ResponseEntity<Student> updateStudent(@PathVariable int rollNo,@RequestBody @Valid StudentRequest studentRequest){
        return new ResponseEntity<>(service.updateStudent(rollNo,studentRequest), HttpStatus.ACCEPTED);
    }
    
    @DeleteMapping("{rollNo}")
    public String deleteJob(@PathVariable("rollNo") int rollNo){
        service.deleteStudent(rollNo);
        return "DELETED";
    }
    
}
