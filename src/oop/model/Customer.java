package oop.model;

public class Customer {

    private final String name;
    private final String email;

    public Customer(String name, String email) {

        if(name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name is required");
        }

        if(email == null || email.isBlank()) {
            throw new IllegalArgumentException("Email is required");
        }

        this.name = name;
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }
}
