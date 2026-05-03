package com.laperpool.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.laperpool.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Integer> {
    Customer findByUser_Username(String username);
}