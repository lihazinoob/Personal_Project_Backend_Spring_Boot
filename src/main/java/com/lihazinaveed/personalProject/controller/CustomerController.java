package com.lihazinaveed.personalProject.controller;

import com.lihazinaveed.personalProject.DTO.customer.AddNewCustomerRequestDTO;
import com.lihazinaveed.personalProject.DTO.customer.CustomerDTO;
import com.lihazinaveed.personalProject.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

public class CustomerController {

    private final CustomerService customerService;


    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }


    @GetMapping("/register")
    public ResponseEntity<CustomerDTO> createNewCustomer(@RequestBody AddNewCustomerRequestDTO addNewCustomerRequestDTO) {

        // call the function of the service layer
        CustomerDTO customer = customerService.createNewCustomer(addNewCustomerRequestDTO);


        return ResponseEntity.status(
                HttpStatus.CREATED
        ).body(
                customer
        );
    }

}
