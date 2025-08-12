package com.example.demo.repository;

import com.example.demo.model.Reservation;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ReservationRepository extends MongoRepository<Reservation, String> {

    // Find all reservations by customerId
    List<Reservation> findByCustomerId(String customerId);

    // Find all reservations by status (e.g. CONFIRMED, CANCELLED)
    List<Reservation> findByStatus(String status);
}
