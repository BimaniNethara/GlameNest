package com.tishani.myapplication2;

import java.io.Serializable;
import java.util.List;

public class Product implements Serializable {

    private String description;
    private String price;
    private List<Integer> imageUrls;
    private int quantity = 1;

    public Product(String description, String price, List<Integer> imageUrls) {
        this.description = description;
        this.price = price;
        this.imageUrls = imageUrls;
    }

    // Getters
    public String getDescription() {
        return description;
    }

    public String getPrice() {
        return price;
    }

    public List<Integer> getImageUrls() {
        return imageUrls;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getTotalPrice() {
        try {
            return Integer.parseInt(price.replaceAll("[^0-9]", "")) * quantity;
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    // Setters
    public void setDescription(String description) {
        this.description = description;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public void setImageUrls(List<Integer> imageUrls) {
        this.imageUrls = imageUrls;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }
}
