package com.urbanease.ui;

import com.urbanease.model.Customer;
import com.urbanease.model.ServiceProvider;
import com.urbanease.patterns.NotificationCenter;
import com.urbanease.service.BookingManager;
import com.urbanease.service.ServiceCatalog;
import com.urbanease.service.UserManager;

import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private final ServiceCatalog catalog;
    private final UserManager userManager;
    private final BookingManager bookingManager;
    private final NotificationCenter notificationCenter;

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginFrame(ServiceCatalog catalog, UserManager userManager,
                      BookingManager bookingManager, NotificationCenter notificationCenter) {
        this.catalog = catalog;
        this.userManager = userManager;
        this.bookingManager = bookingManager;
        this.notificationCenter = notificationCenter;

        setTitle("UrbanEase - Login");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null);

        initUI();
        setVisible(true);
    }

    private void initUI() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));

        JLabel emailLabel = new JLabel("Email:");
        JLabel passwordLabel = new JLabel("Password:");

        emailField = new JTextField();
        passwordField = new JPasswordField();

        JButton customerLoginButton = new JButton("Login as Customer");
        JButton providerLoginButton = new JButton("Login as Provider");

        customerLoginButton.addActionListener(e -> loginCustomer());
        providerLoginButton.addActionListener(e -> loginProvider());

        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(emailLabel);
        panel.add(emailField);
        panel.add(passwordLabel);
        panel.add(passwordField);
        panel.add(customerLoginButton);
        panel.add(providerLoginButton);

        add(panel);
    }

    private void loginCustomer() {
        String email = emailField.getText().trim();
        String pw = new String(passwordField.getPassword());

        Customer c = userManager.loginCustomer(email, pw);
        if (c != null) {
            JOptionPane.showMessageDialog(this, "Welcome, " + c.getName());
            new CustomerDashboardFrame(c, catalog, userManager, bookingManager, notificationCenter);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid customer login");
        }
    }

    private void loginProvider() {
        String email = emailField.getText().trim();
        String pw = new String(passwordField.getPassword());

        ServiceProvider p = userManager.loginProvider(email, pw);
        if (p != null) {
            JOptionPane.showMessageDialog(this, "Welcome, " + p.getName());
            new ProviderDashboardFrame(p, bookingManager, notificationCenter);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid provider login");
        }
    }
}
