package com.lihazinaveed.personalProject.service;

import com.lihazinaveed.personalProject.DTO.customer.AddNewCustomerRequestDTO;
import com.lihazinaveed.personalProject.DTO.customer.CustomerDTO;

public interface CustomerService {

    CustomerDTO createNewCustomer(AddNewCustomerRequestDTO addNewCustomerRequestDTO);
}
