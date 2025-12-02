package com.urbanease.ui;

import com.urbanease.model.*;
import com.urbanease.patterns.HighestRatedStrategy;
import com.urbanease.patterns.NotificationCenter;
import com.urbanease.service.BookingManager;
import com.urbanease.service.ServiceCatalog;
import com.urbanease.service.UserManager;

import javax.swing.*;

public class MainApp {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            // Backend setup
            ServiceCatalog catalog = new ServiceCatalog();
            UserManager userManager = new UserManager();
            NotificationCenter notificationCenter = new NotificationCenter();
            BookingManager bookingManager =
                    new BookingManager(new HighestRatedStrategy(), notificationCenter);

            // Temporary in-memory sample data
            seedDummyData(catalog, userManager);

            // Start UI: Login screenś
            new LoginFrame(catalog, userManager, bookingManager, notificationCenter);
        });
    }

    private static void seedDummyData(ServiceCatalog catalog, UserManager userManager) {
        // Services
        catalog.addService(new CleaningService("S1", "Home Deep Cleaning",
                "Full house cleaning", 800, 500));
        catalog.addService(new AcRepairService("S2", "AC Repair",
                "Standard AC servicing", 600, false));

        // Providers
        ServiceProvider p1 = new ServiceProvider("P1", "Rahul Sharma", "9999999999",
                "rahul@example.com", "123", 500);
        p1.addCategory(ServiceCategory.CLEANING);
        p1.updateRating(5);
        p1.updateRating(4);

        ServiceProvider p2 = new ServiceProvider("P2", "Priya Verma", "8888888888",
                "priya@example.com", "123", 450);
        p2.addCategory(ServiceCategory.CLEANING);
        p2.updateRating(5);

        ServiceProvider p3 = new ServiceProvider("P3", "AC King", "7777777777",
                "ac@example.com", "123", 700);
        p3.addCategory(ServiceCategory.AC_REPAIR);
        p3.updateRating(4);

        userManager.registerProvider(p1);
        userManager.registerProvider(p2);
        userManager.registerProvider(p3);

        // One sample customer (use these credentials to log in)
        Customer c1 = new Customer("C1", "Test Customer", "9000000000",
                "cust@example.com", "123");
        userManager.registerCustomer(c1);
    }
}



