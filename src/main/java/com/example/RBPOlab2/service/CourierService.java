package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Courier;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CourierService {

    private final Map<String, Courier> couriers = new HashMap<>();

    public Courier save(Courier courier) {
        if (courier.getId() == null || courier.getId().trim().isEmpty()) {
            throw new RuntimeException("ID курьера обязателен и не может быть пустым");
        }
        if (couriers.containsKey(courier.getId())) {
            throw new RuntimeException("Курьер с ID '" + courier.getId() + "' уже существует");
        }

        if (courier.getStatus() == null) {
            courier.setStatus("Свободен");
        }
        if (courier.getMaxActiveDeliveries() == null) {
            courier.setMaxActiveDeliveries(3);
        }

        couriers.put(courier.getId(), courier);
        return courier;
    }

    public List<Courier> findAll() {
        return new ArrayList<>(couriers.values());
    }

    public Optional<Courier> findById(String id) {
        return Optional.ofNullable(couriers.get(id));
    }

    public Courier update(String id, Courier courier) {
        if (!couriers.containsKey(id)) {
            throw new RuntimeException("Курьер не найден с id: " + id);
        }
        courier.setId(id);
        couriers.put(id, courier);
        return courier;
    }

    public void delete(String id) {
        couriers.remove(id);
    }

    public List<Courier> findByStatus(String status) {
        return couriers.values().stream()
                .filter(courier -> status.equals(courier.getStatus()))
                .toList();
    }

    public List<Courier> findActiveCouriers() {
        return couriers.values().stream()
                .filter(Courier::isActive)
                .toList();
    }

    public List<Courier> findAvailableCouriers() {
        return couriers.values().stream()
                .filter(courier -> courier.isActive() &&
                        courier.getStatus() == "AVAILABLE")
                .toList();
    }

    public List<Courier> findByVehicleType(String vehicleType) {
        return couriers.values().stream()
                .filter(courier -> vehicleType.equalsIgnoreCase(courier.getVehicleType()))
                .toList();
    }

    public List<Courier> findByNameContaining(String name) {
        return couriers.values().stream()
                .filter(courier -> courier.getFullName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public Courier updateStatus(String id, String status) {
        Courier courier = findById(id)
                .orElseThrow(() -> new RuntimeException("Курьер не найден с id: " + id));
        courier.setStatus(status);
        couriers.put(id, courier);
        return courier;
    }

    public Courier setActiveStatus(String id, boolean active) {
        Courier courier = findById(id)
                .orElseThrow(() -> new RuntimeException("Курьер не найден с id: " + id));
        courier.setActive(active);
        couriers.put(id, courier);
        return courier;
    }

    public int count() {
        return couriers.size();
    }
}