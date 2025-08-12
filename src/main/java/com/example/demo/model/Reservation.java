package com.example.demo.model;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "reservations")
public class Reservation {

    @Id
    private String reservationId;

    @NotBlank(message = "Flight number is required")
    private String flightNumber;

    @NotBlank(message = "Origin is required")
    private String origin;

    @NotBlank(message = "Destination is required")
    private String destination;

    private String seatNumber; 

    @NotBlank(message = "Status is required") 
    private String status;

    @NotBlank(message = "Customer ID is required")
    private String customerId;

    private String paymentId; 

    public Reservation() {}

    public Reservation(String reservationId, String flightNumber, String origin, String destination,
                       String seatNumber, String status, String customerId, String paymentId) {
        this.reservationId = reservationId;
        this.flightNumber = flightNumber;
        this.origin = origin;
        this.destination = destination;
        this.seatNumber = seatNumber;
        this.status = status;
        this.customerId = customerId;
        this.paymentId = paymentId;
    }

    public String getReservationId() { return reservationId; }
    public void setReservationId(String reservationId) { this.reservationId = reservationId; }

    public String getFlightNumber() { return flightNumber; }
    public void setFlightNumber(String flightNumber) { this.flightNumber = flightNumber; }

    public String getOrigin() { return origin; }
    public void setOrigin(String origin) { this.origin = origin; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public String getSeatNumber() { return seatNumber; }
    public void setSeatNumber(String seatNumber) { this.seatNumber = seatNumber; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
}
