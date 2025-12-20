package com.example.RBPOlab2.controller;

import com.example.RBPOlab2.model.Sender;
import com.example.RBPOlab2.service.SenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/senders")
public class SenderController {

    private final SenderService senderService;

    @Autowired
    public SenderController(SenderService senderService) {
        this.senderService = senderService;
    }

    @GetMapping
    public ResponseEntity<List<Sender>> getAllSenders() {
        List<Sender> senders = senderService.findAll();
        return ResponseEntity.ok(senders);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sender> getSenderById(@PathVariable String id) {
        Optional<Sender> sender = senderService.findById(id);
        return sender.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Sender> createSender(@RequestBody Sender sender) {
        try {
            Sender savedSender = senderService.save(sender);
            return ResponseEntity.status(HttpStatus.CREATED).body(savedSender);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sender> updateSender(@PathVariable String id, @RequestBody Sender sender) {
        try {
            Sender updatedSender = senderService.update(id, sender);
            return ResponseEntity.ok(updatedSender);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteSender(@PathVariable String id) {
        try {
            senderService.delete(id);
            return ResponseEntity.noContent().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Sender>> searchSendersByName(@RequestParam String name) {
        List<Sender> senders = senderService.findByNameContaining(name);
        return ResponseEntity.ok(senders);
    }

    @GetMapping("/phone/{phone}")
    public ResponseEntity<Sender> getSenderByPhone(@PathVariable String phone) {
        Optional<Sender> sender = senderService.findByPhone(phone);
        return sender.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/email/{email}")
    public ResponseEntity<List<Sender>> getSendersByEmail(@PathVariable String email) {
        List<Sender> senders = senderService.findByEmail(email);
        return ResponseEntity.ok(senders);
    }
}
