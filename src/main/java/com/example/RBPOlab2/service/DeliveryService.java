package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Delivery;
import com.example.RBPOlab2.model.Courier;
import com.example.RBPOlab2.model.Parcel;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeliveryService {

    private final Map<String, Delivery> deliveries = new HashMap<>();
    private final AtomicLong trackingCounter = new AtomicLong(1000);

    private final CourierService courierService;
    private final ParcelService parcelService;

    public DeliveryService(CourierService courierService, ParcelService parcelService) {
        this.courierService = courierService;
        this.parcelService = parcelService;
    }

    public Delivery save(Delivery delivery) {
        if (delivery.getId() == null || delivery.getId().trim().isEmpty()) {
            String trackingNumber = "TRK" + trackingCounter.getAndIncrement();
            delivery.setId(trackingNumber);
        }

        if (delivery.getParcel() != null && delivery.getParcel().getId() != null) {
            Parcel fullParcel = parcelService.findById(delivery.getParcel().getId())
                    .orElseThrow(() -> new RuntimeException("Посылка не найдена с ID: " + delivery.getParcel().getId()));
            delivery.setParcel(fullParcel);
        }

        if (delivery.getCourier() != null && delivery.getCourier().getId() != null) {
            Courier fullCourier = courierService.findById(delivery.getCourier().getId())
                    .orElseThrow(() -> new RuntimeException("Курьер не найден с ID: " + delivery.getCourier().getId()));
            delivery.setCourier(fullCourier);

            if (delivery.getStatus().equals("ASSIGNED") || delivery.getStatus().equals("IN_TRANSIT")) {
                fullCourier.setStatus("BUSY");
                courierService.update(fullCourier.getId(), fullCourier);
            }
        }

        deliveries.put(delivery.getId(), delivery);
        return delivery;
    }

    public List<Delivery> findAll() {
        return new ArrayList<>(deliveries.values());
    }

    public Optional<Delivery> findById(String id) {
        return Optional.ofNullable(deliveries.get(id));
    }

    public Optional<Delivery> findByTrackingNumber(String trackingNumber) {
        return findById(trackingNumber);
    }

    public Delivery update(String id, Delivery delivery) {
        if (!deliveries.containsKey(id)) {
            throw new RuntimeException("Доставка не найдена с id: " + id);
        }

        if (delivery.getParcel() != null && delivery.getParcel().getId() != null) {
            Parcel fullParcel = parcelService.findById(delivery.getParcel().getId())
                    .orElseThrow(() -> new RuntimeException("Посылка не найдена"));
            delivery.setParcel(fullParcel);
        }

        if (delivery.getCourier() != null && delivery.getCourier().getId() != null) {
            Courier fullCourier = courierService.findById(delivery.getCourier().getId())
                    .orElseThrow(() -> new RuntimeException("Курьер не найдена"));
            delivery.setCourier(fullCourier);

            if (delivery.getStatus().equals("ASSIGNED") || delivery.getStatus().equals("IN_TRANSIT")) {
                fullCourier.setStatus("BUSY");
                courierService.update(fullCourier.getId(), fullCourier);
            } else if (delivery.getStatus().equals("DELIVERED") || delivery.getStatus().equals("CANCELLED")) {
                fullCourier.setStatus("AVAILABLE");
                courierService.update(fullCourier.getId(), fullCourier);
            }
        }

        delivery.setId(id);
        deliveries.put(id, delivery);
        return delivery;
    }

    public void delete(String id) {
        Delivery delivery = deliveries.get(id);
        if (delivery != null && delivery.getCourier() != null) {
            Courier courier = delivery.getCourier();
            courier.setStatus("AVAILABLE");
            courierService.update(courier.getId(), courier);
        }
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

    public List<Delivery> findByCourierId(String courierId) {
        return deliveries.values().stream()
                .filter(delivery -> delivery.getCourier() != null &&
                        courierId.equals(delivery.getCourier().getId()))
                .toList();
    }

    public List<Delivery> findActiveDeliveriesByCourierId(String courierId) {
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

    public Delivery updateStatus(String id, String status) {
        Delivery delivery = findById(id)
                .orElseThrow(() -> new RuntimeException("Доставка не найдена с id: " + id));
        delivery.setStatus(status);

        LocalDateTime now = LocalDateTime.now();
        if (status.equals("ASSIGNED") && delivery.getAssignedAt() == null) {
            delivery.setAssignedAt(now);

            if (delivery.getCourier() != null) {
                Courier courier = delivery.getCourier();
                courier.setStatus("BUSY");
                courierService.update(courier.getId(), courier);
            }
        } else if (status.equals("PICKED_UP") && delivery.getPickedUpAt() == null) {
            delivery.setPickedUpAt(now);
        } else if (status.equals("DELIVERED") && delivery.getDeliveredAt() == null) {
            delivery.setDeliveredAt(now);

            if (delivery.getCourier() != null) {
                Courier courier = delivery.getCourier();
                courier.setStatus("AVAILABLE");
                courierService.update(courier.getId(), courier);
            }
        }

        deliveries.put(id, delivery);
        return delivery;
    }

    public Delivery assignToCourier(String deliveryId, String courierId) {
        Delivery delivery = findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Доставка не найдена с id: " + deliveryId));

        Courier courier = courierService.findById(courierId)
                .orElseThrow(() -> new RuntimeException("Курьер не найден"));

        delivery.setCourier(courier);
        delivery.setAssignedAt(LocalDateTime.now());
        delivery.setStatus("ASSIGNED");

        courier.setStatus("BUSY");
        courierService.update(courierId, courier);

        deliveries.put(deliveryId, delivery);
        return delivery;
    }

    public Delivery markAsDelivered(String deliveryId, String proofOfDelivery, String notes) {
        Delivery delivery = findById(deliveryId)
                .orElseThrow(() -> new RuntimeException("Доставка не найдена с id: " + deliveryId));

        delivery.setStatus("DELIVERED");
        delivery.setDeliveredAt(LocalDateTime.now());
        delivery.setProofOfDelivery(proofOfDelivery);
        delivery.setDeliveryNotes(notes);

        if (delivery.getCourier() != null) {
            Courier courier = delivery.getCourier();
            courier.setStatus("AVAILABLE");
            courierService.update(courier.getId(), courier);
        }

        deliveries.put(deliveryId, delivery);
        return delivery;
    }

    public boolean canCourierAcceptDelivery(String courierId) {
        List<Delivery> activeDeliveries = findActiveDeliveriesByCourierId(courierId);
        Optional<Courier> courier = courierService.findById(courierId);

        return courier.isPresent() &&
                activeDeliveries.size() < courier.get().getMaxActiveDeliveries();
    }

    public int count() {
        return deliveries.size();
    }
}