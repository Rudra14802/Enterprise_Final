package com.example.demo.controller;

import com.example.demo.model.Payment;
import com.example.demo.model.Reservation;
import com.example.demo.service.PaymentService;
import com.example.demo.service.ReservationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;
    private final ReservationService reservationService;

    public PaymentController(PaymentService paymentService, ReservationService reservationService) {
        this.paymentService = paymentService;
        this.reservationService = reservationService;
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAll() {
        return ResponseEntity.ok(paymentService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getOne(@PathVariable String id) {
        var payment = paymentService.getById(id);
        return (payment == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(payment);
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Payment payment) {
        // Validate if reservation exists
        Reservation reservation = reservationService.getById(payment.getReservationId());
        if (reservation == null) {
            return ResponseEntity.badRequest()
                    .body("Reservation with ID " + payment.getReservationId() + " does not exist.");
        }

        Payment saved = paymentService.create(payment);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @Valid @RequestBody Payment incoming) {
        // Validate reservation exists
        Reservation reservation = reservationService.getById(incoming.getReservationId());
        if (reservation == null) {
            return ResponseEntity.badRequest()
                    .body("Reservation with ID " + incoming.getReservationId() + " does not exist.");
        }

        var updated = paymentService.update(id, incoming);
        return (updated == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        return paymentService.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
