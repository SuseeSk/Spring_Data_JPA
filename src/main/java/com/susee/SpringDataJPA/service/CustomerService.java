package com.susee.SpringDataJPA.service;

import com.susee.SpringDataJPA.entity.Customer;
import com.susee.SpringDataJPA.entity.CustomerProfile;
import com.susee.SpringDataJPA.repository.CustomerRepository;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }


    public Customer saveCustomer(Customer customer){

        CustomerProfile customerProfile = customer.getCustomerProfile();

        if(customerProfile != null){
            customerProfile.setCustomer(customer);
        }

        return repo.save(customer);

    }
}
