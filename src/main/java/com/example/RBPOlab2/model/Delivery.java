package com.example.RBPOlab2.model;


import java.time.LocalDateTime;
import java.util.Objects;

public class Delivery {

    private Long id;

    private Parcel parcel;
    private Courier courier;
    private Sender sender;
    private Recipient recipient;

    private String status;
    private LocalDateTime createdAt;
    private LocalDateTime assignedAt;
    private LocalDateTime pickedUpAt;
    private LocalDateTime deliveredAt;
    private LocalDateTime estimatedDelivery;

    private String trackingNumber;
    private String deliveryNotes;
    private String proofOfDelivery;

    public Delivery() {
        this.createdAt = LocalDateTime.now();
        this.status = "CREATED";
    }

    public Delivery(Long id, Parcel parcel, Courier courier, LocalDateTime estimatedDelivery) {
        this();
        this.id = id;
        this.parcel = parcel;
        this.courier = courier;
        this.estimatedDelivery = estimatedDelivery;

        if (parcel != null) {
            this.sender = parcel.getSender();
            this.recipient = parcel.getRecipient();
        }
    }

    // Конструктор со всеми полями
    public Delivery(Long id, Parcel parcel, Courier courier, Sender sender, Recipient recipient,
                    String status, LocalDateTime createdAt, LocalDateTime assignedAt,
                    LocalDateTime pickedUpAt, LocalDateTime deliveredAt, LocalDateTime estimatedDelivery,
                    String trackingNumber, String deliveryNotes, String proofOfDelivery) {
        this.id = id;
        this.parcel = parcel;
        this.courier = courier;
        this.sender = sender;
        this.recipient = recipient;
        this.status = status;
        this.createdAt = createdAt;
        this.assignedAt = assignedAt;
        this.pickedUpAt = pickedUpAt;
        this.deliveredAt = deliveredAt;
        this.estimatedDelivery = estimatedDelivery;
        this.trackingNumber = trackingNumber;
        this.deliveryNotes = deliveryNotes;
        this.proofOfDelivery = proofOfDelivery;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Parcel getParcel() {
        return parcel;
    }

    public void setParcel(Parcel parcel) {
        this.parcel = parcel;
        if (parcel != null) {
            this.sender = parcel.getSender();
            this.recipient = parcel.getRecipient();
        }
    }

    public Courier getCourier() {
        return courier;
    }

    public void setCourier(Courier courier) {
        this.courier = courier;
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

    public String getTrackingNumber() {
        return trackingNumber;
    }

    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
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

    // Полезные методы для бизнес-логики

    /**
     * Проверяет, активна ли доставка (не завершена и не отменена)
     */
    public boolean isActive() {
        return status != "DELIVERED" &&
                status != "CANCELLED" &&
                status != "FAILED";
    }

    public boolean canAssignToCourier() {
        return status == "CREATED" || status == "PENDING";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Delivery delivery = (Delivery) o;
        return Objects.equals(id, delivery.id) &&
                Objects.equals(parcel, delivery.parcel) &&
                Objects.equals(courier, delivery.courier) &&
                Objects.equals(sender, delivery.sender) &&
                Objects.equals(recipient, delivery.recipient) &&
                status == delivery.status &&
                Objects.equals(createdAt, delivery.createdAt) &&
                Objects.equals(assignedAt, delivery.assignedAt) &&
                Objects.equals(pickedUpAt, delivery.pickedUpAt) &&
                Objects.equals(deliveredAt, delivery.deliveredAt) &&
                Objects.equals(estimatedDelivery, delivery.estimatedDelivery) &&
                Objects.equals(trackingNumber, delivery.trackingNumber) &&
                Objects.equals(deliveryNotes, delivery.deliveryNotes) &&
                Objects.equals(proofOfDelivery, delivery.proofOfDelivery);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, parcel, courier, sender, recipient, status, createdAt,
                assignedAt, pickedUpAt, deliveredAt, estimatedDelivery,
                trackingNumber, deliveryNotes, proofOfDelivery);
    }

    @Override
    public String toString() {
        return "Delivery{" +
                "id=" + id +
                ", parcel=" + (parcel != null ? parcel.getId() : "null") +
                ", courier=" + (courier != null ? courier.getId() : "null") +
                ", sender=" + (sender != null ? sender.getId() : "null") +
                ", recipient=" + (recipient != null ? recipient.getId() : "null") +
                ", status=" + status +
                ", createdAt=" + createdAt +
                ", estimatedDelivery=" + estimatedDelivery +
                ", trackingNumber='" + trackingNumber + '\'' +
                '}';
    }
}
