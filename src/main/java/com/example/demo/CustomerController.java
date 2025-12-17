package com.example.demo;

import java.time.LocalDateTime;
import java.util.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
@CrossOrigin("*")
public class CustomerController {

    @Autowired
    private CustomerService service;

    // ------------------ GET ALL ------------------
    @GetMapping
    public ResponseEntity<List<Customer>> list() {
        return ResponseEntity.ok(service.listAll());
    }

    // ------------------ GET ONE ------------------
    @GetMapping("/{id}")
    public ResponseEntity<?> get(@PathVariable("id") Integer id) {

        Optional<Customer> customer = service.findById(id);

        if (customer.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Customer with ID " + id + " not found");
        }

        return ResponseEntity.ok(customer.get());
    }

    // ------------------ CREATE ------------------
    @PostMapping
    public ResponseEntity<?> add(@RequestBody Customer cust) {

        String now = LocalDateTime.now().toString();

        cust.setCreatedAt(now);
        cust.setUpdatedAt(now);

        Customer saved = service.save(cust);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ------------------ BULK CREATE ------------------
    @PostMapping("/bulk")
    public ResponseEntity<?> addBulk(@RequestBody List<Customer> customers) {

        String now = LocalDateTime.now().toString();

        for (Customer c : customers) {
            c.setCreatedAt(now);
            c.setUpdatedAt(now);
        }

        List<Customer> saved = service.saveAll(customers);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // ------------------ UPDATE ------------------
    @PutMapping("/{id}")
    public ResponseEntity<?> update(@RequestBody Customer updated,
                                    @PathVariable("id") Integer id) {

        Optional<Customer> existing = service.findById(id);

        if (existing.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Customer with ID " + id + " not found");
        }

        Customer old = existing.get();

        updated.setId(id);
        updated.setCreatedAt(old.getCreatedAt());
        updated.setUpdatedAt(LocalDateTime.now().toString());

        Customer saved = service.save(updated);

        return ResponseEntity.ok(saved);
    }

    // ------------------ DELETE ------------------
    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable("id") Integer id) {

        Optional<Customer> customer = service.findById(id);

        if (customer.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Customer with ID " + id + " not found");
        }

        service.delete(id);

        return ResponseEntity.ok("Customer with ID " + id + " deleted successfully");
    }
}