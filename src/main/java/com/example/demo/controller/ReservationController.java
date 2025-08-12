// File: src/main/java/com/example/demo/controller/ReservationController.java
package com.example.demo.controller;

import com.example.demo.model.Reservation;
import com.example.demo.service.ReservationService;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.InputStream;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reservations")
public class ReservationController {

    private final ReservationService service;
    private final ObjectMapper objectMapper = new ObjectMapper(); // for static JSON demo

    public ReservationController(ReservationService service) {
        this.service = service;
    }

    // -------- CRUD --------

    @GetMapping
    public ResponseEntity<List<Reservation>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Reservation> getOne(@PathVariable String id) {
        var res = service.getById(id);
        return (res == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(res);
    }

    @GetMapping(params = "customerId")
    public ResponseEntity<List<Reservation>> byCustomer(@RequestParam String customerId) {
        return ResponseEntity.ok(service.getByCustomerId(customerId));
    }

    @GetMapping(params = "status")
    public ResponseEntity<List<Reservation>> byStatus(@RequestParam String status) {
        return ResponseEntity.ok(service.getByStatus(status));
    }

    @PostMapping
    public ResponseEntity<Reservation> create(@Valid @RequestBody Reservation reservation) {
        // service will throw IllegalArgumentException if customerId does not exist
        var saved = service.create(reservation);
        return ResponseEntity.ok(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Reservation> update(@PathVariable String id,
                                              @Valid @RequestBody Reservation incoming) {
        // service may throw IllegalArgumentException if new customerId does not exist
        var updated = service.update(id, incoming);
        return (updated == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        return service.delete(id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }

    // -------- Jackson static JSON demo (reads /resources/data/reservations.json) --------
    @GetMapping("/static")
    public ResponseEntity<List<Reservation>> getStaticReservations() {
        try (InputStream in = getClass().getResourceAsStream("/data/reservations.json")) {
            if (in == null) return ResponseEntity.notFound().build();
            List<Reservation> items = objectMapper.readValue(in, new TypeReference<List<Reservation>>() {});
            return ResponseEntity.ok(items);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }

    // -------- Error handling for validation like "customer does not exist" --------
    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(IllegalArgumentException ex) {
        return ResponseEntity
                .badRequest()
                .body(Map.of("error", ex.getMessage()));
    }
}
