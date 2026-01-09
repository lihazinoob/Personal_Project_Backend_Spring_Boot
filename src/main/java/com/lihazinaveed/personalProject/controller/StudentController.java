package com.lihazinaveed.personalProject.controller;

import com.lihazinaveed.personalProject.DTO.AddNewStudentRequestDTO;
import com.lihazinaveed.personalProject.DTO.StudentDTO;
import com.lihazinaveed.personalProject.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }


    // Define a function that gets a StudentEntity type object from the service/data access layer
    // This should not be done
    @GetMapping("/student")
    public ResponseEntity<List<StudentDTO>> getAllStudents() {
        return ResponseEntity.status(HttpStatus.OK).body(
                studentService.getAllStudents()
        );
    }

    @GetMapping("/student/{id}")
    public ResponseEntity<StudentDTO> getStudent(@PathVariable long id) {
        return ResponseEntity.status(HttpStatus.OK).body(
                studentService.getStudentById(id)
        );
    }

    @PostMapping("/createStudent")
    public ResponseEntity<StudentDTO> createNewStudent(@RequestBody AddNewStudentRequestDTO addNewStudentRequestDTO) {
        return ResponseEntity.status(HttpStatus.CREATED).body(
                studentService.createStudent(addNewStudentRequestDTO)
        );
    }
}
