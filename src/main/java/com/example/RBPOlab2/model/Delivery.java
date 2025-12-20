package com.example.RBPOlab2.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Delivery {
    private String id;

    private Parcel parcel;
    private Courier courier;

    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime assignedAt;
    private LocalDateTime pickedUpAt;
    private LocalDateTime deliveredAt;
    private LocalDateTime estimatedDelivery;
    private String deliveryNotes;
    private String proofOfDelivery;

    public Delivery() {
        this.createdAt = LocalDateTime.now();
        this.status = "CREATED";
    }

    public Delivery(String id, Parcel parcel, Courier courier, LocalDateTime estimatedDelivery) {
        this();
        this.id = id;
        this.parcel = parcel;
        this.courier = courier;
        this.estimatedDelivery = estimatedDelivery;
    }

    public Delivery(String id, Parcel parcel, Courier courier,
                    String status, LocalDateTime createdAt, LocalDateTime assignedAt,
                    LocalDateTime pickedUpAt, LocalDateTime deliveredAt, LocalDateTime estimatedDelivery,
                    String deliveryNotes, String proofOfDelivery) {
        this.id = id;
        this.parcel = parcel;
        this.courier = courier;
        this.status = status;
        this.createdAt = createdAt;
        this.assignedAt = assignedAt;
        this.pickedUpAt = pickedUpAt;
        this.deliveredAt = deliveredAt;
        this.estimatedDelivery = estimatedDelivery;
        this.deliveryNotes = deliveryNotes;
        this.proofOfDelivery = proofOfDelivery;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Parcel getParcel() {
        return parcel;
    }

    public void setParcel(Parcel parcel) {
        this.parcel = parcel;
    }

    public Courier getCourier() {
        return courier;
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getAssignedAt() {
        return assignedAt;
    }

    public void setAssignedAt(LocalDateTime assignedAt) {
        this.assignedAt = assignedAt;
    }

    public LocalDateTime getPickedUpAt() {
        return pickedUpAt;
    }

    public void setPickedUpAt(LocalDateTime pickedUpAt) {
        this.pickedUpAt = pickedUpAt;
    }

    public LocalDateTime getDeliveredAt() {
        return deliveredAt;
    }

    public void setDeliveredAt(LocalDateTime deliveredAt) {
        this.deliveredAt = deliveredAt;
    }

    public LocalDateTime getEstimatedDelivery() {
        return estimatedDelivery;
    }

    public void setEstimatedDelivery(LocalDateTime estimatedDelivery) {
        this.estimatedDelivery = estimatedDelivery;
    }

    public String getDeliveryNotes() {
        return deliveryNotes;
    }

    public void setDeliveryNotes(String deliveryNotes) {
        this.deliveryNotes = deliveryNotes;
    }

    public String getProofOfDelivery() {
        return proofOfDelivery;
    }

    public void setProofOfDelivery(String proofOfDelivery) {
        this.proofOfDelivery = proofOfDelivery;
    }

    public boolean isActive() {
        return !status.equals("DELIVERED") &&
                !status.equals("CANCELLED") &&
                !status.equals("FAILED");
    }

    public boolean canAssignToCourier() {
        return status.equals("CREATED") || status.equals("PENDING");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Delivery delivery = (Delivery) o;
        return Objects.equals(id, delivery.id) &&
                Objects.equals(parcel, delivery.parcel) &&
                Objects.equals(courier, delivery.courier) &&
                Objects.equals(status, delivery.status) &&
                Objects.equals(createdAt, delivery.createdAt) &&
                Objects.equals(assignedAt, delivery.assignedAt) &&
                Objects.equals(pickedUpAt, delivery.pickedUpAt) &&
                Objects.equals(deliveredAt, delivery.deliveredAt) &&
                Objects.equals(estimatedDelivery, delivery.estimatedDelivery) &&
                Objects.equals(deliveryNotes, delivery.deliveryNotes) &&
                Objects.equals(proofOfDelivery, delivery.proofOfDelivery);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, parcel, courier, status, createdAt,
                assignedAt, pickedUpAt, deliveredAt, estimatedDelivery,
                deliveryNotes, proofOfDelivery);
    }

    @Override
    public String toString() {
        return "Delivery{" +
                "id='" + id + '\'' +
                ", parcel=" + parcel +
                ", courier=" + (courier != null ? courier.getId() : "null") +
                ", status='" + status + '\'' +
                ", createdAt=" + createdAt +
                ", estimatedDelivery=" + estimatedDelivery +
                '}';
    }
}