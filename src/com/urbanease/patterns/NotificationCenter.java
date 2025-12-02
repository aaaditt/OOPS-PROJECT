package com.urbanease.patterns;

import com.urbanease.model.Booking;

import java.util.ArrayList;
import java.util.List;

public class NotificationCenter {

    private List<BookingObserver> observers = new ArrayList<>();

    public void registerObserver(BookingObserver observer) {
        observers.add(observer);
    }

    public void notifyBookingCreated(Booking booking) {
        for (BookingObserver o : observers) {
            o.onBookingCreated(booking);
        }
    }

    public void notifyStatusChanged(Booking booking) {
        for (BookingObserver o : observers) {
            o.onStatusChanged(booking);
        }
    }
}
