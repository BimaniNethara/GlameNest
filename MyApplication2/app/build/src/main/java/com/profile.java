package com.tishani.myapplication2;

public class profile {

    // --- Profile Attributes ---
    private String name;
    private String email;
    private String phoneNumber;
    private String shippingAddress; // Could be a simple string or a separate Address object
    private String profileImageUrl; // URL or path to the user's profile picture

    // --- Constructor ---
    // A constructor allows you to create a Profile object and initialize its fields
    public profile(String name, String email, String phoneNumber, String shippingAddress, String profileImageUrl) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.shippingAddress = shippingAddress;
        this.profileImageUrl = profileImageUrl;
    }

    // --- Default Constructor (Optional but good practice) ---
    // This allows creating a Profile object without immediately setting all fields.
    // Fields will be null or default values, and can be set later using setters.
    public profile() {
        // Default constructor does nothing, fields will be initialized to null
    }

    // --- Getter Methods ---
    // Getters allow other parts of your application to read the profile data.

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public String getProfileImageUrl() {
        return profileImageUrl;
    }

    // --- Setter Methods ---
    // Setters allow other parts of your application to modify the profile data.

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public void setProfileImageUrl(String profileImageUrl) {
        this.profileImageUrl = profileImageUrl;
    }

    // --- Optional: toString() method for easy debugging ---
    @Override
    public String toString() {
        return "Profile{" +
                "name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", phoneNumber='" + phoneNumber + '\'' +
                ", shippingAddress='" + shippingAddress + '\'' +
                ", profileImageUrl='" + profileImageUrl + '\'' +
                '}';
    }
}
