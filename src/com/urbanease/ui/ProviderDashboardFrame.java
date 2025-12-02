package com.urbanease.ui;

import com.urbanease.model.Booking;
import com.urbanease.model.ServiceProvider;
import com.urbanease.patterns.BookingObserver;
import com.urbanease.patterns.NotificationCenter;
import com.urbanease.service.BookingManager;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

public class ProviderDashboardFrame extends JFrame implements BookingObserver {

    private final ServiceProvider provider;
    private final BookingManager bookingManager;

    private DefaultListModel<Booking> bookingListModel;
    private JList<Booking> bookingList;

    public ProviderDashboardFrame(ServiceProvider provider,
                                  BookingManager bookingManager,
                                  NotificationCenter notificationCenter) {
        this.provider = provider;
        this.bookingManager = bookingManager;

        notificationCenter.registerObserver(this);

        setTitle("UrbanEase - Provider Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(700, 400);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        setLayout(new BorderLayout());

        bookingListModel = new DefaultListModel<>();
        refreshBookings();

        bookingList = new JList<>(bookingListModel);

        add(new JLabel("Bookings for " + provider.getName()), BorderLayout.NORTH);
        add(new JScrollPane(bookingList), BorderLayout.CENTER);
    }

    private void refreshBookings() {
        bookingListModel.clear();
        List<Booking> providerBookings = bookingManager.getAllBookings().stream()
                .filter(b -> b.getProvider().equals(provider))
                .collect(Collectors.toList());
        for (Booking b : providerBookings) {
            bookingListModel.addElement(b);
        }
    }

    @Override
    public void onBookingCreated(Booking booking) {
        if (booking.getProvider().equals(provider)) {
            bookingListModel.addElement(booking);
        }
    }

    @Override
    public void onStatusChanged(Booking booking) {
        if (booking.getProvider().equals(provider)) {
            bookingList.repaint();
        }
    }
}

