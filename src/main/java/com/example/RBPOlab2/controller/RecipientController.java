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
    public ResponseEntity<Recipient> getRecipientById(@PathVariable String id) {
        Optional<Recipient> recipient = recipientService.findById(id);
        return recipient.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST /api/recipients - создать нового получателя
    @PostMapping
    public ResponseEntity<Recipient> createRecipient(@RequestBody Recipient recipient) {
        try {
            Recipient savedRecipient = recipientService.save(recipient);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedRecipient);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null); // или вернуть сообщение об ошибке
        }
    }

    // PUT /api/recipients/{id} - обновить получателя
    @PutMapping("/{id}")
    public ResponseEntity<Recipient> updateRecipient(@PathVariable String id, @RequestBody Recipient recipient) { // String
        try {
            Recipient updatedRecipient = recipientService.update(id, recipient);
            return ResponseEntity.ok(updatedRecipient);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DELETE /api/recipients/{id} - удалить получателя
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecipient(@PathVariable String id) { // ИЗМЕНЕНО: String
        try {
            recipientService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    // Остальные методы без изменений, но тоже будут использовать String
}