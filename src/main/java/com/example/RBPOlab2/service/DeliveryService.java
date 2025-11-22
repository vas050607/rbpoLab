package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Delivery;
import com.example.RBPOlab2.model.Courier;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeliveryService {

    private final Map<Long, Delivery> deliveries = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);
    private final AtomicLong trackingCounter = new AtomicLong(1000);

    public Delivery save(Delivery delivery) {
        if (delivery.getId() == null) {
            delivery.setId(idCounter.getAndIncrement());
            if (delivery.getTrackingNumber() == null) {
                delivery.setTrackingNumber("TRK" + trackingCounter.getAndIncrement());
            }
        }
        deliveries.put(delivery.getId(), delivery);
        return delivery;
    }

    public List<Delivery> findAll() {
        return new ArrayList<>(deliveries.values());
    }

    public Optional<Delivery> findById(Long id) {
        return Optional.ofNullable(deliveries.get(id));
    }

    public Optional<Delivery> findByTrackingNumber(String trackingNumber) {
        return deliveries.values().stream()
                .filter(delivery -> trackingNumber.equals(delivery.getTrackingNumber()))
                .findFirst();
    }

    public Delivery update(Long id, Delivery delivery) {
        if (!deliveries.containsKey(id)) {
            throw new RuntimeException("Доставка не найдена с id: " + id);
        }
        delivery.setId(id);
        deliveries.put(id, delivery);
        return delivery;
    }

    public void delete(Long id) {
        deliveries.remove(id);
    }

    public List<Delivery> findByStatus(String status) {
        return deliveries.values().stream()
                .filter(delivery -> status.equals(delivery.getStatus()))
                .toList();
    }

    public List<Delivery> findActiveDeliveries() {
        return deliveries.values().stream()
                .filter(Delivery::isActive)
                .toList();
    }

    public List<Delivery> findByCourierId(Long courierId) {
        return deliveries.values().stream()
                .filter(delivery -> delivery.getCourier() != null &&
                        courierId.equals(delivery.getCourier().getId()))
                .toList();
    }

    public List<Delivery> findActiveDeliveriesByCourierId(Long courierId) {
        return deliveries.values().stream()
                .filter(delivery -> delivery.getCourier() != null &&
                        courierId.equals(delivery.getCourier().getId()) &&
                        delivery.isActive())
                .toList();
    }

    public List<Delivery> findByParcelId(Long parcelId) {
        return deliveries.values().stream()
                .filter(delivery -> delivery.getParcel() != null &&
                        parcelId.equals(delivery.getParcel().getId()))
                .toList();
    }

    public Delivery updateStatus(Long id, String status) {
        Delivery delivery = findById(id)
                .orElseThrow(() -> new RuntimeException("Доставка не найдена с id: " + id));
        delivery.setStatus(status);

        LocalDateTime now = LocalDateTime.now();
        switch (status) {
            case "ASSIGNED" -> {
                if (delivery.getAssignedAt() == null) {
                    delivery.setAssignedAt(now);
                }
            }
            case "PICKED_UP" -> {
                if (delivery.getPickedUpAt() == null) {
                    delivery.setPickedUpAt(now);
                }
            }
            case "DELIVERED" -> {
                if (delivery.getDeliveredAt() == null) {
                    delivery.setDeliveredAt(now);
                }
            }
        }

        deliveries.put(id, delivery);
        return delivery;
    }

    public Delivery assignToCourier(Long deliveryId, Courier courier) {
        Delivery delivery = findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Доставка не найдена с id: " + deliveryId));

        delivery.setCourier(courier);
        delivery.setAssignedAt(LocalDateTime.now());
        delivery.setStatus("ASSIGNED");

        deliveries.put(deliveryId, delivery);
        return delivery;
    }

    public Delivery markAsDelivered(Long deliveryId, String proofOfDelivery, String notes) {
        Delivery delivery = findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Доставка не найдена с id: " + deliveryId));

        delivery.setStatus("DELIVERED");
        delivery.setDeliveredAt(LocalDateTime.now());
        delivery.setProofOfDelivery(proofOfDelivery);
        delivery.setDeliveryNotes(notes);

        deliveries.put(deliveryId, delivery);
        return delivery;
    }

    public boolean canCourierAcceptDelivery(Long courierId, CourierService courierService) {
        List<Delivery> activeDeliveries = findActiveDeliveriesByCourierId(courierId);
        Optional<Courier> courier = courierService.findById(courierId);

        return courier.isPresent() &&
                activeDeliveries.size() < courier.get().getMaxActiveDeliveries();
    }

    public int count() {
        return deliveries.size();
    }
}