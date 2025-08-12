package com.example.demo.repository;

import com.example.demo.model.Payment;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface PaymentRepository extends MongoRepository<Payment, String> {

    // Find all payments by reservationId
    List<Payment> findByReservationId(String reservationId);

    // Find all payments by status (e.g. PAID, FAILED)
    List<Payment> findByStatus(String status);
}
