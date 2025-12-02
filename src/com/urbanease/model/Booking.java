package com.urbanease.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Booking {

    private final String bookingId;
    private Customer customer;
    private Service service;
    private ServiceProvider provider;
    private LocalDateTime scheduledTime;
    private BookingStatus status;
    private Review review;

    public Booking(Customer customer, Service service, ServiceProvider provider,
                   LocalDateTime scheduledTime) {
        this.bookingId = UUID.randomUUID().toString();
        this.customer = customer;
        this.service = service;
        this.provider = provider;
        this.scheduledTime = scheduledTime;
        this.status = BookingStatus.PENDING;
    }

    public String getBookingId() { return bookingId; }
    public Customer getCustomer() { return customer; }
    public Service getService() { return service; }
    public ServiceProvider getProvider() { return provider; }
    public LocalDateTime getScheduledTime() { return scheduledTime; }
    public BookingStatus getStatus() { return status; }
    public Review getReview() { return review; }

    public void setStatus(BookingStatus status) { this.status = status; }
    public void setReview(Review review) { this.review = review; }

    @Override
    public String toString() {
        return "Booking " + bookingId + " | " + service.getName() + " | " + status;
    }
}
