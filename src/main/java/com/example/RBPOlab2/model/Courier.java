package com.example.RBPOlab2.model;

import java.util.Objects;

public class Courier {

    // Поля класса
    private String id;
    private String firstName;
    private String lastName;
    private String phone;
    private String email;
    private String vehicleType;
    private String vehicleDetails;
    private String status;
    private boolean active;
    private Integer maxActiveDeliveries;

    public Courier() {
        this.active = true;
        this.status = "AVAILABLE";
        this.maxActiveDeliveries = 3;
    }

    public Courier(String id, String firstName, String lastName, String phone, String vehicleType) {
        this();
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.vehicleType = vehicleType;
    }

    public Courier(String id, String firstName, String lastName, String phone, String email,
                   String vehicleType, String vehicleDetails, String status,
                   boolean active, Integer maxActiveDeliveries) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.email = email;
        this.vehicleType = vehicleType;
        this.vehicleDetails = vehicleDetails;
        this.status = status;
        this.active = active;
        this.maxActiveDeliveries = maxActiveDeliveries;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFullName() {
        return firstName + " " + lastName;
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

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getVehicleDetails() {
        return vehicleDetails;
    }

    public void setVehicleDetails(String vehicleDetails) {
        this.vehicleDetails = vehicleDetails;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public Integer getMaxActiveDeliveries() {
        return maxActiveDeliveries;
    }

    public void setMaxActiveDeliveries(Integer maxActiveDeliveries) {
        this.maxActiveDeliveries = maxActiveDeliveries;
    }


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Courier courier = (Courier) o;
        return active == courier.active &&
                Objects.equals(id, courier.id) &&
                Objects.equals(firstName, courier.firstName) &&
                Objects.equals(lastName, courier.lastName) &&
                Objects.equals(phone, courier.phone) &&
                Objects.equals(email, courier.email) &&
                Objects.equals(vehicleType, courier.vehicleType) &&
                Objects.equals(vehicleDetails, courier.vehicleDetails) &&
                status == courier.status &&
                Objects.equals(maxActiveDeliveries, courier.maxActiveDeliveries);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, phone, email, vehicleType,
                vehicleDetails, status, active, maxActiveDeliveries);
    }

    @Override
    public String toString() {
        return "Courier{" +
                "id=" + id +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", phone='" + phone + '\'' +
                ", email='" + email + '\'' +
                ", vehicleType='" + vehicleType + '\'' +
                ", vehicleDetails='" + vehicleDetails + '\'' +
                ", status=" + status +
                ", active=" + active +
                ", maxActiveDeliveries=" + maxActiveDeliveries +
                '}';
    }
}
