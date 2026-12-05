package com.day2.day2.controller;

import com.day2.day2.entity.StudentEntity;
import com.day2.day2.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @PostMapping("/user")
    public StudentEntity create(@RequestBody StudentEntity studentEntity){
        return studentService.create(studentEntity);
    }

    @GetMapping("/user")
    public List<StudentEntity> getAllStudents(){
        return studentService.getAllStudents();
    }

    @GetMapping("/user/{id}")
    public StudentEntity getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    @DeleteMapping("/user/{id}")
    public String deleteStudent(@PathVariable Long id){
        studentService.deleteStudent(id);
        return "Student Deleted SuccessFully";
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken csrfToken) {
        return csrfToken;
    }

}
