package com.day2.day2.controller;

import com.day2.day2.entity.StudentEntity;
import com.day2.day2.service.StudentService;
import com.day2.day2.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private UserService userService;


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

    @PatchMapping("/user/{id}")
    public StudentEntity updateStudentPartial(
            @PathVariable Long id,@RequestBody StudentEntity studentEntity){
        return studentService.updateStudentPartial(id ,studentEntity);
    }

    @GetMapping("/csrf")
    public CsrfToken csrf(CsrfToken csrfToken) {
        return csrfToken;
    }

    @GetMapping("/users")
    public Object getUsers() {
        return userService.getUsers();
    }

}
