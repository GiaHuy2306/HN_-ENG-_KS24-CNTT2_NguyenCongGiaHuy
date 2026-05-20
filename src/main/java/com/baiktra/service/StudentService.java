package com.baiktra.service;

import com.baiktra.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public interface StudentService {
    List<Student> findAll();
    Student findById(Long id);
    Student save(Student student);
    Student update(Long id, Student updateStudent);
    Student patch(Long id, Map<String, Object> fields);
    void delete(Long id);
}
