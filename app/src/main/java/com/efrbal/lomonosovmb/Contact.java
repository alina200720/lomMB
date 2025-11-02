package com.efrbal.lomonosovmb;

public class Contact {
    private String department;
    private String phoneNumber;

    public Contact(String department, String phoneNumber) {
        this.department = department;
        this.phoneNumber = phoneNumber;
    }

    public String getDepartment() {
        return department;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
