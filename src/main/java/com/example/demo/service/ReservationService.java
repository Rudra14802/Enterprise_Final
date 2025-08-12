package com.example.demo.service;

import com.example.demo.model.Reservation;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.ReservationRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.util.List;

@Service
@Validated
public class ReservationService {

    private final ReservationRepository reservationRepo;
    private final CustomerRepository customerRepo;

    public ReservationService(ReservationRepository reservationRepo,
                              CustomerRepository customerRepo) {
        this.reservationRepo = reservationRepo;
        this.customerRepo = customerRepo;
    }

    public List<Reservation> getAll() {
        return reservationRepo.findAll();
    }

    public Reservation getById(String reservationId) {
        return reservationRepo.findById(reservationId).orElse(null);
    }

    public List<Reservation> getByCustomerId(String customerId) {
        return reservationRepo.findByCustomerId(customerId);
    }

    public List<Reservation> getByStatus(String status) {
        return reservationRepo.findByStatus(status);
    }

    public Reservation create(@Valid Reservation reservation) {
        if (!customerRepo.existsById(reservation.getCustomerId())) {
            throw new IllegalArgumentException("Customer with ID " + reservation.getCustomerId() + " does not exist.");
        }
        return reservationRepo.save(reservation);
    }

    public Reservation update(String id, @Valid Reservation incoming) {
        return reservationRepo.findById(id)
                .map(existing -> {
                    if (incoming.getCustomerId() != null &&
                        !customerRepo.existsById(incoming.getCustomerId())) {
                        throw new IllegalArgumentException("Customer with ID " + incoming.getCustomerId() + " does not exist.");
                    }
                    existing.setFlightNumber(incoming.getFlightNumber());
                    existing.setOrigin(incoming.getOrigin());
                    existing.setDestination(incoming.getDestination());
                    existing.setSeatNumber(incoming.getSeatNumber());
                    existing.setStatus(incoming.getStatus());
                    existing.setCustomerId(incoming.getCustomerId());
                    existing.setPaymentId(incoming.getPaymentId());
                    return reservationRepo.save(existing);
                })
                .orElse(null);
    }

    public boolean delete(String id) {
        if (!reservationRepo.existsById(id)) return false;
        reservationRepo.deleteById(id);
        return true;
    }
}
