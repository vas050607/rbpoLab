package com.example.RBPOlab2.controller;

import com.example.RBPOlab2.model.Parcel;
import com.example.RBPOlab2.service.ParcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/parcels")
public class ParcelController {

    private final ParcelService parcelService;

    @Autowired
    public ParcelController(ParcelService parcelService) {
        this.parcelService = parcelService;
    }

    @GetMapping
    public ResponseEntity<List<Parcel>> getAllParcels() {
        List<Parcel> parcels = parcelService.findAll();
        return ResponseEntity.ok(parcels);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Parcel> getParcelById(@PathVariable Long id) {
        Optional<Parcel> parcel = parcelService.findById(id);
        return parcel.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Parcel> createParcel(@RequestBody Parcel parcel) {
        Parcel savedParcel = parcelService.save(parcel);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedParcel);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Parcel> updateParcel(@PathVariable Long id, @RequestBody Parcel parcel) {
        try {
            Parcel updatedParcel = parcelService.update(id, parcel);
            return ResponseEntity.ok(updatedParcel);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteParcel(@PathVariable Long id) {
        try {
            parcelService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Parcel>> getParcelsByStatus(@PathVariable String status) {
        List<Parcel> parcels = parcelService.findByStatus(status);
        return ResponseEntity.ok(parcels);
    }

    @GetMapping("/sender/{senderId}")
    public ResponseEntity<List<Parcel>> getParcelsBySender(@PathVariable String senderId) {
        List<Parcel> parcels = parcelService.findBySenderId(senderId);
        return ResponseEntity.ok(parcels);
    }

    @GetMapping("/recipient/{recipientId}")
    public ResponseEntity<List<Parcel>> getParcelsByRecipient(@PathVariable String recipientId) {
        List<Parcel> parcels = parcelService.findByRecipientId(recipientId);
        return ResponseEntity.ok(parcels);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Parcel> updateParcelStatus(@PathVariable Long id, @RequestParam String status) {
        try {
            Parcel updatedParcel = parcelService.updateStatus(id, status);
            return ResponseEntity.ok(updatedParcel);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
