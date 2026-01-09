package com.lihazinaveed.personalProject.service;

import com.lihazinaveed.personalProject.DTO.AddNewStudentRequestDTO;
import com.lihazinaveed.personalProject.DTO.StudentDTO;

import java.util.List;

public interface StudentService {

    // This service layer will take the Data as Entity and then returns
    // them as a form of DTO
    List<StudentDTO> getAllStudents();

    StudentDTO getStudentById(long id);

    StudentDTO createStudent(AddNewStudentRequestDTO addNewStudentRequestDTO);
}
