package com.lihazinaveed.personalProject.service.impl;

import com.lihazinaveed.personalProject.DTO.customer.AddNewCustomerRequestDTO;
import com.lihazinaveed.personalProject.DTO.customer.CustomerDTO;
import com.lihazinaveed.personalProject.entity.CustomerEntity;
import com.lihazinaveed.personalProject.repository.CustomerRepository;
import com.lihazinaveed.personalProject.service.CustomerService;
import org.springframework.stereotype.Service;

@Service
public class CustomerServiceImplementation implements CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerServiceImplementation(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    @Override
    public CustomerDTO createNewCustomer(AddNewCustomerRequestDTO addNewCustomerRequestDTO) {
        // create new Entity object of the customer type
        CustomerEntity customerEntity = new CustomerEntity();


        // extract the required information from the request DTO
        String name = addNewCustomerRequestDTO.getName();
        String email = addNewCustomerRequestDTO.getEmail();
        String phoneNumber = addNewCustomerRequestDTO.getPhoneNumber();

        // set the information into the customerEntity object
        customerEntity.setUsername(name);
        customerEntity.setEmail(email);
        customerEntity.setMobileNumber(phoneNumber);

        // now call the save function of the customer repository to save the customer entity
        customerRepository.save(customerEntity);

        return new CustomerDTO(
                customerEntity.getUsername(),
                customerEntity.getEmail(),
                customerEntity.getMobileNumber()
        );
    }
}
