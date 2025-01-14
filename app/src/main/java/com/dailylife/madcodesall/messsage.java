package com.dailylife.madcodesall;

public class messsage {
    private String name;
    private String mobileNumber;
    private String message;

    public void message() {
        // Default constructor required for Firebase
    }

    public messsage(String name, String mobileNumber, String message) {
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.message = message;
    }

    // Getters and setters for name, mobileNumber, and message
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
