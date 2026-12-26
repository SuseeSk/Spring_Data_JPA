package com.susee.SpringDataJPA.controller;

//import com.susee.SpringDataJPA.entity.Customer;
import com.susee.SpringDataJPA.entity.CustomerOrder;
import com.susee.SpringDataJPA.entity.Customers;
import com.susee.SpringDataJPA.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/orders")
public class CustomerController {

    private CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

//    @PostMapping
//    public ResponseEntity<Customer> createCustomer(
//          @RequestBody Customer customer
//    )
//    {
//        Customer savedCustomer = service.saveCustomer(customer);
//
//        return ResponseEntity
//                .status(HttpStatus.CREATED)
//                .body(savedCustomer);
//    }

//    @PostMapping
//    public Customers saveCustomer(@RequestBody Customers customers){
//        return service.saveCustomer(customers);
//    }
//
//    @GetMapping
//    public List<Customers> getAllCustomers(){
//        return service.getAllCustomers();
//    }
//
//    @GetMapping("/{id}")
//    public Optional<Customers> getCustomerById(@PathVariable Long id){
//        return service.getCustomersById(id);
//    }

    @PostMapping("/customer/{customerId}")
    public CustomerOrder saveOrder(
            @PathVariable Long customerId,
            @RequestBody CustomerOrder order
    ){
        return service.saveOrder(customerId,order);
    }

    @GetMapping("/customer/{customerId}")
    public List<CustomerOrder> getOrders(
            @PathVariable Long customerId
    ){
        return service.getOrderByCustomer(customerId);
    }
}
