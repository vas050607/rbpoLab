package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Recipient;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class RecipientService {
    private final Map<String, Recipient> recipients = new HashMap<>();
    public Recipient save(Recipient recipient) {
        if (recipient.getId() == null || recipient.getId().trim().isEmpty()) {
            throw new RuntimeException("ID получателя обязателен и не может быть пустым");
        }

        if (recipients.containsKey(recipient.getId())) {
            throw new RuntimeException("Получатель с ID '" + recipient.getId() + "' уже существует");
        }

        recipients.put(recipient.getId(), recipient);
        return recipient;
    }

    public List<Recipient> findAll() {
        return new ArrayList<>(recipients.values());
    }

    public Optional<Recipient> findById(String id) {
        return Optional.ofNullable(recipients.get(id));
    }

    public Recipient update(String id, Recipient recipient) {
        if (!recipients.containsKey(id)) {
            throw new RuntimeException("Получатель не найден с id: " + id);
        }
        recipient.setId(id);
        recipients.put(id, recipient);
        return recipient;
    }

    public void delete(String id) {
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