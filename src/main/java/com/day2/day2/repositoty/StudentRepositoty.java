package com.day2.day2.repositoty;

import com.day2.day2.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepositoty extends JpaRepository<StudentEntity,Long> {

    List<StudentEntity> id(Long id);


}
