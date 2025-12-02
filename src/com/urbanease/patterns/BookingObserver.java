package com.urbanease.patterns;

import com.urbanease.model.Booking;

public interface BookingObserver {
    void onBookingCreated(Booking booking);
    void onStatusChanged(Booking booking);
}
