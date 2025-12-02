package com.urbanease.ui;

import com.urbanease.exception.NoProviderAvailableException;
import com.urbanease.model.*;
import com.urbanease.patterns.BookingObserver;
import com.urbanease.patterns.NotificationCenter;
import com.urbanease.service.BookingManager;
import com.urbanease.service.ServiceCatalog;
import com.urbanease.service.UserManager;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;

public class CustomerDashboardFrame extends JFrame implements BookingObserver {

    private final Customer customer;
    private final ServiceCatalog catalog;
    private final UserManager userManager;
    private final BookingManager bookingManager;

    private JList<Service> serviceList;
    private DefaultListModel<Service> serviceListModel;

    private JList<Booking> bookingList;
    private DefaultListModel<Booking> bookingListModel;

    public CustomerDashboardFrame(Customer customer, ServiceCatalog catalog,
                                  UserManager userManager, BookingManager bookingManager,
                                  NotificationCenter notificationCenter) {
        this.customer = customer;
        this.catalog = catalog;
        this.userManager = userManager;
        this.bookingManager = bookingManager;

        notificationCenter.registerObserver(this);

        setTitle("UrbanEase - Customer Dashboard");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(900, 450);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        setLayout(new BorderLayout());

        // Left: services
        serviceListModel = new DefaultListModel<>();
        for (Service s : catalog.getAllServices()) {
            serviceListModel.addElement(s);
        }
        serviceList = new JList<>(serviceListModel);

        JButton bookButton = new JButton("Book Selected Service");
        bookButton.addActionListener(e -> bookSelectedService());

        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.add(new JLabel("Available Services"), BorderLayout.NORTH);
        leftPanel.add(new JScrollPane(serviceList), BorderLayout.CENTER);
        leftPanel.add(bookButton, BorderLayout.SOUTH);

        // Right: bookings
        bookingListModel = new DefaultListModel<>();
        for (Booking b : customer.getBookings()) {
            bookingListModel.addElement(b);
        }
        bookingList = new JList<>(bookingListModel);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(new JLabel("Your Bookings"), BorderLayout.NORTH);
        rightPanel.add(new JScrollPane(bookingList), BorderLayout.CENTER);

        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.CENTER);
    }

    private void bookSelectedService() {
        Service selected = serviceList.getSelectedValue();
        if (selected == null) {
            JOptionPane.showMessageDialog(this, "Select a service first");
            return;
        }

        // For now, just use current time + 1 minute
        List<ServiceProvider> providers =
                userManager.getProvidersForCategory(selected.getCategory());

        try {
            Booking booking = bookingManager.createBooking(
                    customer,
                    selected,
                    LocalDateTime.now().plusMinutes(1),
                    providers
            );
            bookingListModel.addElement(booking);
            JOptionPane.showMessageDialog(this,
                    "Booking created: " + booking.getBookingId());
        } catch (NoProviderAvailableException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    // BookingObserver callbacks
    @Override
    public void onBookingCreated(Booking booking) {
        if (booking.getCustomer().equals(customer)) {
            bookingListModel.addElement(booking);
        }
    }

    @Override
    public void onStatusChanged(Booking booking) {
        if (booking.getCustomer().equals(customer)) {
            // force the JList to repaint and show new status text
            bookingList.repaint();
        }
    }
}
