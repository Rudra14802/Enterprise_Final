package com.example.demo.service;

import com.example.demo.model.Payment;
import com.example.demo.repository.PaymentRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public List<Payment> getAll() {
        return repository.findAll();
    }

    public Payment getById(String paymentId) {
        return repository.findById(paymentId).orElse(null);
    }

    public List<Payment> getByReservationId(String reservationId) {
        return repository.findByReservationId(reservationId);
    }

    public List<Payment> getByStatus(String status) {
        return repository.findByStatus(status);
    }

    public Payment create(@Valid Payment payment) {
        return repository.save(payment);
    }

    public Payment update(String id, @Valid Payment incoming) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setReservationId(incoming.getReservationId());
                    existing.setAmount(incoming.getAmount());
                    existing.setPaymentDate(incoming.getPaymentDate());
                    existing.setPaymentMethod(incoming.getPaymentMethod());
                    existing.setStatus(incoming.getStatus());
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
