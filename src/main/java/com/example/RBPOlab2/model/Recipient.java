package com.example.RBPOlab2.model;

import java.util.Objects;

public class Recipient {

    private String id;
    private String name;
    private String phone;
    private String email;
    private String deliveryAddress;
    private String deliveryInstructions;

    public Recipient() {
    }

    public Recipient(String id, String name, String phone, String deliveryAddress) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.deliveryAddress = deliveryAddress;
    }

    public Recipient(String id, String name, String phone, String email,
                     String deliveryAddress, String deliveryInstructions) {
        this.id = id;
        this.name = name;
        this.phone = phone;
        this.email = email;
        this.deliveryAddress = deliveryAddress;
        this.deliveryInstructions = deliveryInstructions;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public String getDeliveryInstructions() {
        return deliveryInstructions;
    }

    public void setDeliveryInstructions(String deliveryInstructions) {
        this.deliveryInstructions = deliveryInstructions;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Recipient recipient = (Recipient) o;
        return Objects.equals(id, recipient.id) &&
                Objects.equals(name, recipient.name) &&
                Objects.equals(phone, recipient.phone) &&
                Objects.equals(email, recipient.email) &&
                Objects.equals(deliveryAddress, recipient.deliveryAddress) &&
                Objects.equals(deliveryInstructions, recipient.deliveryInstructions);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, phone, email, deliveryAddress, deliveryInstructions);
    }

    @Override
    public String toString() {
        return "Recipient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", deliveryAddress='" + deliveryAddress + '\'' +
                ", deliveryInstructions='" + deliveryInstructions + '\'' +
                '}';
    }
}