package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Sender;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class SenderService {

    private final Map<String, Sender> senders = new HashMap<>();

    public Sender save(Sender sender) {
        if (sender.getId() == null || sender.getId().trim().isEmpty()) {
            throw new RuntimeException("ID отправителя обязателен и не может быть пустым");
        }

        if (senders.containsKey(sender.getId())) {
            throw new RuntimeException("Отправитель с ID '" + sender.getId() + "' уже существует");
        }

        senders.put(sender.getId(), sender);
        return sender;
    }

    public List<Sender> findAll() {
        return new ArrayList<>(senders.values());
    }

    public Optional<Sender> findById(String id) {
        return Optional.ofNullable(senders.get(id));
    }

    public Sender update(String id, Sender sender) {
        if (!senders.containsKey(id)) {
            throw new RuntimeException("Отправитель не найден с id: " + id);
        }
        sender.setId(id);
        senders.put(id, sender);
        return sender;
    }

    public void delete(String id) {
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