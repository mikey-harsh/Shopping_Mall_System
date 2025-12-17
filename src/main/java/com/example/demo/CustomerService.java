package com.example.demo;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    @Autowired
    private CustomerRepository repo;

    public List<Customer> listAll() {
        return repo.findAll();
    }

    public Optional<Customer> findById(Integer id) {
        return repo.findById(id);
    }

    public Customer save(Customer customer) {
        return repo.save(customer);
    }

    public List<Customer> saveAll(List<Customer> customers) {
        return repo.saveAll(customers);
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}