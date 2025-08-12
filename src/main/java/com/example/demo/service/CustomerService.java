package com.example.demo.service;

import com.example.demo.model.Customer;
import com.example.demo.repository.CustomerRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
public class CustomerService {

    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    public List<Customer> getAll() {
        return repository.findAll();
    }

    public Customer getById(String customerId) {
        return repository.findById(customerId).orElse(null);
    }

    public Customer getByEmail(String email) {
        return repository.findByEmail(email).orElse(null);
    }

    public Customer create(@Valid Customer customer) {
        return repository.save(customer);
    }

    public Customer update(String id, @Valid Customer incoming) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(incoming.getFirstName());
                    existing.setLastName(incoming.getLastName());
                    existing.setEmail(incoming.getEmail());
                    existing.setPhone(incoming.getPhone());
                    existing.setPassportNumber(incoming.getPassportNumber());
                    return repository.save(existing);
                })
                .orElse(null);
    }

    public boolean delete(String id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }
}
