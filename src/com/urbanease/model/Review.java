
package com.urbanease.model;

import java.time.LocalDateTime;

public class Review {
    private int rating;
    private String comment;
    private LocalDateTime createdAt;

    public Review(int rating, String comment) {
        this.rating = rating;
        this.comment = comment;
        this.createdAt = LocalDateTime.now();
    }

    public int getRating() { return rating; }
    public String getComment() { return comment; }
    public LocalDateTime getCreatedAt() { return createdAt; }
}
