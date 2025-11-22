package com.example.RBPOlab2.controller;

import com.example.RBPOlab2.model.Recipient;
import com.example.RBPOlab2.service.RecipientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/recipients")
public class RecipientController {

    private final RecipientService recipientService;

    @Autowired
    public RecipientController(RecipientService recipientService) {
        this.recipientService = recipientService;
    }

    @GetMapping
    public ResponseEntity<List<Recipient>> getAllRecipients() {
        List<Recipient> recipients = recipientService.findAll();
        return ResponseEntity.ok(recipients);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recipient> getRecipientById(@PathVariable Long id) {
        Optional<Recipient> recipient = recipientService.findById(id);
        return recipient.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Recipient> createRecipient(@RequestBody Recipient recipient) {
        Recipient savedRecipient = recipientService.save(recipient);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedRecipient);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Recipient> updateRecipient(@PathVariable Long id, @RequestBody Recipient recipient) {
        try {
            Recipient updatedRecipient = recipientService.update(id, recipient);
            return ResponseEntity.ok(updatedRecipient);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipient(@PathVariable Long id) {
        try {
            recipientService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

       @GetMapping("/search")
    public ResponseEntity<List<Recipient>> searchRecipientsByName(@RequestParam String name) {
        List<Recipient> recipients = recipientService.findByNameContaining(name);
        return ResponseEntity.ok(recipients);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<Recipient> getRecipientByPhone(@PathVariable String phone) {
        Optional<Recipient> recipient = recipientService.findByPhone(phone);
        return recipient.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/address/{address}")
    public ResponseEntity<List<Recipient>> getRecipientsByAddress(@PathVariable String address) {
        List<Recipient> recipients = recipientService.findByDeliveryAddress(address);
        return ResponseEntity.ok(recipients);
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Recipient>> getRecipientsByEmail(@PathVariable String email) {
        List<Recipient> recipients = recipientService.findByEmail(email);
        return ResponseEntity.ok(recipients);
    }
}