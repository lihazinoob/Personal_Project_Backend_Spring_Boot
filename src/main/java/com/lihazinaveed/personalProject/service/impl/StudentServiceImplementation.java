package com.lihazinaveed.personalProject.service.impl;

import com.lihazinaveed.personalProject.DTO.AddNewStudentRequestDTO;
import com.lihazinaveed.personalProject.DTO.StudentDTO;
import com.lihazinaveed.personalProject.entity.StudentEntity;
import com.lihazinaveed.personalProject.repository.StudentRepository;
import com.lihazinaveed.personalProject.service.StudentService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImplementation implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImplementation(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<StudentEntity> studentEntities = studentRepository.findAll();
        return studentEntities.stream().map(studentEntity -> new StudentDTO(studentEntity.getId(), studentEntity.getName(), studentEntity.getEmail())).toList();
    }

    @Override
    public StudentDTO getStudentById(long id) {
        Optional<StudentEntity> studentEntityOptional = studentRepository.findById(id);
        if (studentEntityOptional.isPresent()) {
            StudentEntity studentEntity = studentEntityOptional.get();
            return new StudentDTO(
                    studentEntity.getId(),
                    studentEntity.getName(),
                    studentEntity.getEmail()
            );
        } else {
            throw new IllegalArgumentException("No Student found with this id: " + id);
        }
    }

    @Override
    public StudentDTO createStudent(AddNewStudentRequestDTO addNewStudentRequestDTO) {
        StudentEntity studentEntity = new StudentEntity();
        studentEntity.setName(addNewStudentRequestDTO.getName());
        studentEntity.setEmail(addNewStudentRequestDTO.getEmail());
        studentRepository.save(studentEntity);

        return new StudentDTO(
                studentEntity.getId(),
                studentEntity.getName(),
                studentEntity.getEmail()
        );
    }
}
