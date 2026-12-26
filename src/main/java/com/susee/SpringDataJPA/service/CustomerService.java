package com.susee.SpringDataJPA.service;

import com.susee.SpringDataJPA.entity.CustomerOrder;
//import com.susee.SpringDataJPA.entity.CustomerProfile;
import com.susee.SpringDataJPA.entity.Customers;
import com.susee.SpringDataJPA.repository.CustomerOrderRepository;
import com.susee.SpringDataJPA.repository.CustomerRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    @Autowired
    private CustomerOrderRepository orderRepository;

    @Autowired
    private CustomerRepository customerRepository;

//    public CustomerService(CustomerRepository repo) {
//        this.repo = repo;
//    }


//    public Customer saveCustomer(Customer customer){
//
//        CustomerProfile customerProfile = customer.getCustomerProfile();
//
//        if(customerProfile != null){
//            customerProfile.setCustomer(customer);
//        }
//
//        return repo.save(customer);
//
//    }

//    @Transactional
//    public Customers saveCustomer(Customers customer){
//
//        if(customer.getOrders() != null) {
//            for (CustomerOrder order : customer.getOrders()) {
//                order.setCustomer(customer);
//            }
//        }
//
//        return repo.save(customer);
//    }

    public CustomerOrder saveOrder(Long customerId,
                                   CustomerOrder order){

        Customers customer = customerRepository.findById(customerId).orElseThrow(
                () -> new RuntimeException("Customer not found")
        );

        order.setCustomer(customer);

        return orderRepository.save(order);

    }

    public List<CustomerOrder> getOrderByCustomer(Long customerId){
        return orderRepository.findByCustomerId(customerId);
    }

//    public List<Customers> getAllCustomers(){
//        return repo.findAll();
//    }
//
//    public Optional<Customers> getCustomersById(Long id){
//        return repo.findById(id);
//    }


}
