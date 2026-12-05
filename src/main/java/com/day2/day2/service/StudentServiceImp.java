package com.day2.day2.service;

import com.day2.day2.entity.StudentEntity;
import com.day2.day2.repositoty.StudentRepositoty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImp implements StudentService{

    @Autowired
    private StudentRepositoty studentRepositoty;

    @Override
    public StudentEntity create(StudentEntity studentEntity) {
        return studentRepositoty.save(studentEntity);
    }

    @Override
    public List<StudentEntity> getAllStudents() {
        return studentRepositoty.findAll();
    }

    @Override
    public StudentEntity getStudentById(Long id) {
        return studentRepositoty.findById(id)
                .orElseThrow(()-> new RuntimeException("Student not found"));
    }

    @Override
    public void deleteStudent(Long id) {
        if(!studentRepositoty.existsById(id)){
            throw new RuntimeException("Student not Found");
        }

        studentRepositoty.deleteById(id);
    }

    @Override
    public StudentEntity updateStudentPartial(Long id, StudentEntity studentEntity) {
        StudentEntity studentEntity1 = studentRepositoty.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        if (studentEntity.getName() != null) {
            studentEntity1.setName(studentEntity.getName());
        }

        if (studentEntity.getCity() != null) {
            studentEntity1.setCity(studentEntity.getCity());
        }

        if (studentEntity.getCollege() != null) {
            studentEntity1.setCollege(studentEntity.getCollege());
        }

        return studentRepositoty.save(studentEntity1);
    }
}
