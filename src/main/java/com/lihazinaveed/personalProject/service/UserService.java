package com.lihazinaveed.personalProject.service;

import com.lihazinaveed.personalProject.DTO.RegisterRequestDTO;
import com.lihazinaveed.personalProject.DTO.UserDTO;

public interface UserService {

    UserDTO createUser(RegisterRequestDTO registerRequestDTO);
}
