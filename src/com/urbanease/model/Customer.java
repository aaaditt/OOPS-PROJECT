package com.urbanease.model;

import java.util.ArrayList;
import java.util.List;

public class Customer extends User {

    private List<Booking> bookings = new ArrayList<>();

    public Customer(String userId, String name, String phone, String email, String password) {
        super(userId, name, phone, email, password);
    }

    public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public List<Booking> getBookings() {
        return bookings;
    }
}
