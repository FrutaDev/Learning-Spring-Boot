package com.romero.demo.controller;

import com.romero.demo.model.Student;
import com.romero.demo.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @RequestMapping("/")
    public String index() {
        return "hello";
    }

    @GetMapping(path="students", produces = {"application/json"})
    public List<Student> getStudents() {
        return studentService.getStudents();
    }

    @PostMapping("student")
    public Student addStudent(@RequestBody Student student) {
        System.out.println("addStudent " + student);
        studentService.addNewStudent(student);
        return student;
    }
 
    @GetMapping("student/{studentId}")
    public ResponseEntity<Optional<Student>> getStudent(@PathVariable int studentId) {
        return new ResponseEntity<>( studentService.getStudent(studentId), HttpStatus.ACCEPTED);
    }

    @PutMapping("student")
    public Optional<Student> updateStudent(@RequestBody Student student) {
        studentService.addNewStudent(student);
        return studentService.getStudent(student.getId());
    }

    @DeleteMapping("student/{postId}")
    public String deleteStudent(@PathVariable int postId) {
        studentService.deleteById(postId);
        return "user deleted";
    }
}
