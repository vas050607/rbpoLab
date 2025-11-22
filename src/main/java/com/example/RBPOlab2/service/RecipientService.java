package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Recipient;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class RecipientService {

    private final Map<Long, Recipient> recipients = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Recipient save(Recipient recipient) {
        if (recipient.getId() == null) {
            recipient.setId(idCounter.getAndIncrement());
        }
        recipients.put(recipient.getId(), recipient);
        return recipient;
    }

    public List<Recipient> findAll() {
        return new ArrayList<>(recipients.values());
    }

    public Optional<Recipient> findById(Long id) {
        return Optional.ofNullable(recipients.get(id));
    }

    public Recipient update(Long id, Recipient recipient) {
        if (!recipients.containsKey(id)) {
            throw new RuntimeException("Получатель не найден с id: " + id);
        }
        recipient.setId(id);
        recipients.put(id, recipient);
        return recipient;
    }

    public void delete(Long id) {
        recipients.remove(id);
    }

    public List<Recipient> findByNameContaining(String name) {
        return recipients.values().stream()
                .filter(recipient -> recipient.getName() != null &&
                        recipient.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public Optional<Recipient> findByPhone(String phone) {
        return recipients.values().stream()
                .filter(recipient -> phone.equals(recipient.getPhone()))
                .findFirst();
    }

    public List<Recipient> findByDeliveryAddress(String address) {
        return recipients.values().stream()
                .filter(recipient -> recipient.getDeliveryAddress() != null &&
                        recipient.getDeliveryAddress().toLowerCase().contains(address.toLowerCase()))
                .toList();
    }

    public List<Recipient> findByEmail(String email) {
        return recipients.values().stream()
                .filter(recipient -> email.equals(recipient.getEmail()))
                .toList();
    }

    public int count() {
        return recipients.size();
    }
}