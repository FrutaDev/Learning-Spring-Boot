package com.romero.demo.service;

import com.romero.demo.model.Student;
import com.romero.demo.repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;

    public List<Student> getStudents(){
        return studentRepo.findAll();
    }

    public void addNewStudent(Student student){
        studentRepo.save(student);
    }

    public Optional<Student> getStudent(int id){
        return studentRepo.findById(id);
    }

    public List<Student> getByName(String name){
        return studentRepo.findByName(name);
    }

    public void deleteById(int studentId){
        studentRepo.deleteById(studentId);
    }
//    public void updateStudent(Student student){
//        studentRepo.updateStudent(student);
//    }
//
//    public void deleteStudent(int id) {
//        studentRepo.deleteStudent(id);
//    }
}
