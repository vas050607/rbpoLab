package com.example.RBPOlab2.controller;

import com.example.RBPOlab2.model.Delivery;
import com.example.RBPOlab2.model.Courier;
import com.example.RBPOlab2.service.DeliveryService;
import com.example.RBPOlab2.service.CourierService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/deliveries")
public class DeliveryController {

    private final DeliveryService deliveryService;
    private final CourierService courierService;

    @Autowired
    public DeliveryController(DeliveryService deliveryService, CourierService courierService) {
        this.deliveryService = deliveryService;
        this.courierService = courierService;
    }

    @GetMapping
    public ResponseEntity<List<Delivery>> getAllDeliveries() {
        List<Delivery> deliveries = deliveryService.findAll();
        return ResponseEntity.ok(deliveries);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Delivery> getDeliveryById(@PathVariable String id) {
        Optional<Delivery> delivery = deliveryService.findById(id);
        return delivery.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Delivery> createDelivery(@RequestBody Delivery delivery) {
        try {
            if (delivery.getStatus() == null) {
                delivery.setStatus("CREATED");
            }

            Delivery savedDelivery = deliveryService.save(delivery);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedDelivery);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Delivery> updateDelivery(@PathVariable String id, @RequestBody Delivery delivery) {
        try {
            Delivery updatedDelivery = deliveryService.update(id, delivery);
            return ResponseEntity.ok(updatedDelivery);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDelivery(@PathVariable String id) {
        try {
            deliveryService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Delivery>> getDeliveriesByStatus(@PathVariable String status) {
        List<Delivery> deliveries = deliveryService.findByStatus(status);
        return ResponseEntity.ok(deliveries);
    }

    @GetMapping("/active")
    public ResponseEntity<List<Delivery>> getActiveDeliveries() {
        List<Delivery> deliveries = deliveryService.findActiveDeliveries();
        return ResponseEntity.ok(deliveries);
    }

    @GetMapping("/courier/{courierId}")
    public ResponseEntity<List<Delivery>> getDeliveriesByCourier(@PathVariable String courierId) {
        List<Delivery> deliveries = deliveryService.findByCourierId(courierId);
        return ResponseEntity.ok(deliveries);
    }

    @GetMapping("/courier/{courierId}/active")
    public ResponseEntity<List<Delivery>> getActiveDeliveriesByCourier(@PathVariable String courierId) {
        List<Delivery> deliveries = deliveryService.findActiveDeliveriesByCourierId(courierId);
        return ResponseEntity.ok(deliveries);
    }

    @GetMapping("/parcel/{parcelId}")
    public ResponseEntity<List<Delivery>> getDeliveriesByParcel(@PathVariable Long parcelId) {
        List<Delivery> deliveries = deliveryService.findByParcelId(parcelId);
        return ResponseEntity.ok(deliveries);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Delivery> updateDeliveryStatus(@PathVariable String id, @RequestParam String status) {
        try {
            Delivery updatedDelivery = deliveryService.updateStatus(id, status);
            return ResponseEntity.ok(updatedDelivery);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/assign")
    public ResponseEntity<Delivery> assignDeliveryToCourier(@PathVariable String id, @RequestParam String courierId) {
        try {
            if (!deliveryService.canCourierAcceptDelivery(courierId)) {
                return ResponseEntity.status(HttpStatus.CONFLICT).body(null);
            }

            Delivery assignedDelivery = deliveryService.assignToCourier(id, courierId);
            return ResponseEntity.ok(assignedDelivery);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PatchMapping("/{id}/deliver")
    public ResponseEntity<Delivery> markDeliveryAsDelivered(
            @PathVariable String id,
            @RequestParam String proofOfDelivery,
            @RequestParam(required = false) String notes) {
        try {
            Delivery deliveredDelivery = deliveryService.markAsDelivered(id, proofOfDelivery, notes);
            return ResponseEntity.ok(deliveredDelivery);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/courier/{courierId}/can-accept")
    public ResponseEntity<Boolean> canCourierAcceptDelivery(@PathVariable String courierId) {
        boolean canAccept = deliveryService.canCourierAcceptDelivery(courierId);
        return ResponseEntity.ok(canAccept);
    }
}