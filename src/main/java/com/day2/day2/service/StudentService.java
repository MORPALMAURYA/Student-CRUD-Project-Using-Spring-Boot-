package com.day2.day2.service;

import com.day2.day2.entity.StudentEntity;
import com.day2.day2.repositoty.StudentRepositoty;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface StudentService {
    StudentEntity create(StudentEntity studentEntity);

    List<StudentEntity> getAllStudents();

    StudentEntity getStudentById(Long id);

    void deleteStudent(Long id);

    StudentEntity updateStudentPartial(Long id, StudentEntity studentEntity);
}
