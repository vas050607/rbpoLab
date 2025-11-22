package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Sender;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class SenderService {

    private final Map<Long, Sender> senders = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public Sender save(Sender sender) {
        if (sender.getId() == null) {
            sender.setId(idCounter.getAndIncrement());
        }
        senders.put(sender.getId(), sender);
        return sender;
    }

    public List<Sender> findAll() {
        return new ArrayList<>(senders.values());
    }

    public Optional<Sender> findById(Long id) {
        return Optional.ofNullable(senders.get(id));
    }

    public Sender update(Long id, Sender sender) {
        if (!senders.containsKey(id)) {
            throw new RuntimeException("Отправитель не найден с id: " + id);
        }
        sender.setId(id);
        senders.put(id, sender);
        return sender;
    }

    public void delete(Long id) {
        senders.remove(id);
    }

    public List<Sender> findByNameContaining(String name) {
        return senders.values().stream()
                .filter(sender -> sender.getName() != null &&
                        sender.getName().toLowerCase().contains(name.toLowerCase()))
                .toList();
    }

    public Optional<Sender> findByPhone(String phone) {
        return senders.values().stream()
                .filter(sender -> phone.equals(sender.getPhone()))
                .findFirst();
    }

    public List<Sender> findByEmail(String email) {
        return senders.values().stream()
                .filter(sender -> email.equals(sender.getEmail()))
                .toList();
    }

    public int count() {
        return senders.size();
    }
}