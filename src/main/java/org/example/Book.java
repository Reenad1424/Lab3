package org.example;

import java.util.ArrayList;

class Book extends Media {
    private int stock;
    private ArrayList<Review> reviews = new ArrayList<>();

    public Book(){}
    public Book(String title, String auteur, String ISBN, double price, int stock) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public ArrayList<Review> getReviews() {
        return reviews;
    }

    public void setReviews(ArrayList<Review> reviews) {
        this.reviews = reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public double getAverageRating() {
        if (reviews.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (int i = 0; i < reviews.size(); i++) {
            sum = sum + reviews.get(i).getRating();
        }
        return sum / reviews.size();
    }

    public void purchase(User user) {
        if (this.stock > 0) {
            this.stock = this.stock - 1;
            user.getPurchasedMedia().add(this);
        } else {
            System.out.println("Out of stock!");
        }
    }

    public boolean isBestseller() {
        if (getAverageRating() >= 4.5) {
            return true;
        } else {
            return false;
        }
    }

    public void restock(int quantity) {
        this.stock = this.stock + quantity;
        System.out.println("Adding " + quantity + " items...");

    }


    @Override
    public String getMediaType() {
        if (getAverageRating() >= 4.5) {
            return "Bestselling Book";
        } else {
            return "Book";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", Stock: " + stock + ", Average Rating: " + getAverageRating() + ", Type: " + getMediaType();
    }
}



