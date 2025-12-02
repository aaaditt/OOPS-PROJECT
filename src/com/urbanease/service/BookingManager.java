package com.urbanease.service;

import com.urbanease.exception.NoProviderAvailableException;
import com.urbanease.model.*;
import com.urbanease.patterns.NotificationCenter;
import com.urbanease.patterns.ProviderSelectionStrategy;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookingManager {

    private List<Booking> bookings = new ArrayList<>();
    private ProviderSelectionStrategy selectionStrategy;
    private NotificationCenter notificationCenter;

    public BookingManager(ProviderSelectionStrategy selectionStrategy,
                          NotificationCenter notificationCenter) {
        this.selectionStrategy = selectionStrategy;
        this.notificationCenter = notificationCenter;
    }

    public List<Booking> getAllBookings() {
        return bookings;
    }

    public Booking createBooking(Customer customer, Service service,
                                 LocalDateTime time,
                                 List<ServiceProvider> availableProviders)
            throws NoProviderAvailableException {

        ServiceProvider provider = selectionStrategy.selectProvider(availableProviders);
        if (provider == null) {
            throw new NoProviderAvailableException("No providers available for " + service.getName());
        }

        Booking booking = new Booking(customer, service, provider, time);
        bookings.add(booking);
        customer.addBooking(booking);

        notificationCenter.notifyBookingCreated(booking);

        startBookingLifecycleThread(booking);

        return booking;
    }

    // Simulate ON_THE_WAY → IN_PROGRESS → COMPLETED using a thread
    private void startBookingLifecycleThread(Booking booking) {
        Thread t = new Thread(() -> {
            try {
                booking.setStatus(BookingStatus.ASSIGNED);
                notificationCenter.notifyStatusChanged(booking);
                Thread.sleep(3000);

                booking.setStatus(BookingStatus.ON_THE_WAY);
                notificationCenter.notifyStatusChanged(booking);
                Thread.sleep(3000);

                booking.setStatus(BookingStatus.IN_PROGRESS);
                notificationCenter.notifyStatusChanged(booking);
                Thread.sleep(3000);

                booking.setStatus(BookingStatus.COMPLETED);
                notificationCenter.notifyStatusChanged(booking);

            } catch (InterruptedException e) {
                // Here you could log or handle interruption
            }
        });
        t.start();
    }
}
