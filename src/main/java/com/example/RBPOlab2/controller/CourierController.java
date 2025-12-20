package com.example.RBPOlab2.controller;

import com.example.RBPOlab2.model.Courier;
import com.example.RBPOlab2.service.CourierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/couriers")
public class CourierController {

    private final CourierService courierService;

    @Autowired
    public CourierController(CourierService courierService) {
        this.courierService = courierService;
    }

    @GetMapping
    public ResponseEntity<List<Courier>> getAllCouriers() {
        List<Courier> couriers = courierService.findAll();
        return ResponseEntity.ok(couriers);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Courier> getCourierById(@PathVariable String id) {
        Optional<Courier> courier = courierService.findById(id);
        return courier.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Courier> createCourier(@RequestBody Courier courier) {
        Courier savedCourier = courierService.save(courier);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedCourier);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Courier> updateCourier(@PathVariable String id, @RequestBody Courier courier) {
        try {
            Courier updatedCourier = courierService.update(id, courier);
            return ResponseEntity.ok(updatedCourier);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourier(@PathVariable String id) {
        try {
            courierService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Courier>> getCouriersByStatus(@PathVariable String status) {
        List<Courier> couriers = courierService.findByStatus(status);
        return ResponseEntity.ok(couriers);
    }

    @GetMapping("/active")
    public ResponseEntity<List<Courier>> getActiveCouriers() {
        List<Courier> couriers = courierService.findActiveCouriers();
        return ResponseEntity.ok(couriers);
    }

    @GetMapping("/available")
    public ResponseEntity<List<Courier>> getAvailableCouriers() {
        List<Courier> couriers = courierService.findAvailableCouriers();
        return ResponseEntity.ok(couriers);
    }

    @GetMapping("/vehicle/{vehicleType}")
    public ResponseEntity<List<Courier>> getCouriersByVehicleType(@PathVariable String vehicleType) {
        List<Courier> couriers = courierService.findByVehicleType(vehicleType);
        return ResponseEntity.ok(couriers);
    }

    @GetMapping("/search")
    public ResponseEntity<List<Courier>> searchCouriersByName(@RequestParam String name) {
        List<Courier> couriers = courierService.findByNameContaining(name);
        return ResponseEntity.ok(couriers);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Courier> updateCourierStatus(@PathVariable String id, @RequestParam String status) {
        try {
            Courier updatedCourier = courierService.updateStatus(id, status);
            return ResponseEntity.ok(updatedCourier);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/active")
    public ResponseEntity<Courier> updateCourierActiveStatus(@PathVariable String id, @RequestParam boolean active) {
        try {
            Courier updatedCourier = courierService.setActiveStatus(id, active);
            return ResponseEntity.ok(updatedCourier);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/max-deliveries")
    public ResponseEntity<Courier> updateMaxDeliveries(@PathVariable String id, @RequestParam Integer maxDeliveries) {
        try {
            Courier courier = courierService.findById(id)
                    .orElseThrow(() -> new RuntimeException("Курьер не найден"));
            courier.setMaxActiveDeliveries(maxDeliveries);
            Courier updatedCourier = courierService.update(id, courier);
            return ResponseEntity.ok(updatedCourier);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}