package com.myapp.model;

public class User {
    private String name;
    private String email;
    private String password;
    private String dob;
    private int age;
    private String aadhar;
    private String phone;
    private String address;

    public User(String name, String email, String password, String dob, int age, String aadhar, String phone, String address) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.dob = dob;
        this.age = age;
        this.aadhar = aadhar;
        this.phone = phone;
        this.address = address;
    }

    // Getters and Setters
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getDob() { return dob; }
    public int getAge() { return age; }
    public String getAadhar() { return aadhar; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setDob(String dob) { this.dob = dob; }
    public void setAge(int age) { this.age = age; }
    public void setAadhar(String aadhar) { this.aadhar = aadhar; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }
}

