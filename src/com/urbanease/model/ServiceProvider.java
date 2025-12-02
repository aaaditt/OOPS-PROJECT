package com.urbanease.model;

import java.util.ArrayList;
import java.util.List;

public class ServiceProvider extends User implements Comparable<ServiceProvider> {

    private List<ServiceCategory> categories = new ArrayList<>();
    private double rating;
    private int completedJobs;
    private double basePricePerJob;

    public ServiceProvider(String userId, String name, String phone, String email, String password,
                           double basePricePerJob) {
        super(userId, name, phone, email, password);
        this.basePricePerJob = basePricePerJob;
    }

    public void addCategory(ServiceCategory category) { categories.add(category); }
    public List<ServiceCategory> getCategories() { return categories; }
    public double getRating() { return rating; }
    public int getCompletedJobs() { return completedJobs; }
    public double getBasePricePerJob() { return basePricePerJob; }

    public void updateRating(int newRating) {
        double total = rating * completedJobs + newRating;
        completedJobs++;
        rating = total / completedJobs;
    }

    @Override
    public int compareTo(ServiceProvider other) {
        // higher rating first
        return Double.compare(other.rating, this.rating);
    }

    @Override
    public String toString() {
        return name + " | Rating: " + rating + " | ₹" + basePricePerJob;
    }
}
