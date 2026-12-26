//package com.susee.SpringDataJPA.entity;
//
//import jakarta.persistence.*;
//
//import java.util.List;
//
//@Entity
//@Table(name = "customer")
//public class Customer {
//
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String name;
//    private String email;
//
////    @OneToOne(
////            mappedBy = "customer",
////            cascade = CascadeType.ALL
////    )
////private CustomerProfile customerProfile;
//    @OneToMany(
//            mappedBy = "customer",
//            cascade = CascadeType.ALL
//    )
//    private List<CustomerOrder> order;
//
//
//    public Customer(){}
//
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getName() {
//        return name;
//    }
//
//    public void setName(String name) {
//        this.name = name;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
////    public CustomerProfile getCustomerProfile() {
////        return customerProfile;
////    }
////
////    public void setCustomerProfile(CustomerProfile customerProfile) {
////        this.customerProfile = customerProfile;
////    }
//
//
//    public List<CustomerOrder> getOrder() {
//        return order;
//    }
//
//    public void setOrder(List<CustomerOrder> order) {
//        this.order = order;
//    }
//}
