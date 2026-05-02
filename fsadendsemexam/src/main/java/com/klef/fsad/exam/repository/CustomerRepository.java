package com.klef.fsad.exam.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.klef.fsad.exam.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}
