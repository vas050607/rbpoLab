package com.example.RBPOlab2.model;

import java.util.Objects;

public class Parcel {

    private Long id;
    private String description;
    private double weight;
    private String dimensions;
    private String status;

    private Sender sender;
    private Recipient recipient;

    public Parcel() {
    }

    public Parcel(Long id, String description, double weight, String dimensions,
                  Sender sender, Recipient recipient) {
        this.id = id;
        this.description = description;
        this.weight = weight;
        this.dimensions = dimensions;
        this.sender = sender;
        this.recipient = recipient;
        this.status = "CREATED";
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getDimensions() {
        return dimensions;
    }

    public void setDimensions(String dimensions) {
        this.dimensions = dimensions;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Sender getSender() {
        return sender;
    }

    public void setSender(Sender sender) {
        this.sender = sender;
    }

    public Recipient getRecipient() {
        return recipient;
    }

    public void setRecipient(Recipient recipient) {
        this.recipient = recipient;
    }

    // Переопределение методов equals, hashCode и toString для удобства

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Parcel parcel = (Parcel) o;
        return Double.compare(weight, parcel.weight) == 0 &&
                Objects.equals(id, parcel.id) &&
                Objects.equals(description, parcel.description) &&
                Objects.equals(dimensions, parcel.dimensions) &&
                status == parcel.status &&
                Objects.equals(sender, parcel.sender) &&
                Objects.equals(recipient, parcel.recipient);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, description, weight, dimensions, status, sender, recipient);
    }

    @Override
    public String toString() {
        return "Parcel{" +
                "id=" + id +
                ", description='" + description + '\'' +
                ", weight=" + weight +
                ", dimensions='" + dimensions + '\'' +
                ", status=" + status +
                ", sender=" + (sender != null ? sender.getId() : "null") +
                ", recipient=" + (recipient != null ? recipient.getId() : "null") +
                '}';
    }
}
