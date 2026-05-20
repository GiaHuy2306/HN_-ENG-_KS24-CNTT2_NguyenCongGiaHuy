package com.baiktra.service;

import com.baiktra.model.Student;
import com.baiktra.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student findById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    @Override
    public Student save(Student student) {
        student.setId(null);
        return studentRepository.save(student);
    }

    @Override
    public Student update(Long id, Student updateStudent) {
        Student existingStudent = findById(id);

        if(existingStudent != null){
            existingStudent.setFullName(updateStudent.getFullName());
            existingStudent.setEmail(updateStudent.getEmail());
            existingStudent.setGpa(updateStudent.getGpa());
        }

        return null;
    }

    @Override
    public Student patch(Long id, Map<String, Object> fields) {
        Student existingStudent = findById(id);

        if (existingStudent == null){
            return null;
        }

        if (fields.containsKey("name")){
            existingStudent.setFullName((String) fields.get("name"));
        }

        if (fields.containsKey("email")){
            existingStudent.setEmail((String) fields.get("email"));
        }

        if (fields.containsKey("gpa")){
            existingStudent.setGpa(Double.parseDouble(fields.get("gpa").toString()));
        }

        return studentRepository.save(existingStudent);
    }

    @Override
    public void delete(Long id) {
        Student existingStudent = findById(id);

        if (existingStudent != null) {
            studentRepository.delete(existingStudent);
        }
    }
}
