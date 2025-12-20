package com.example.RBPOlab2.service;

import com.example.RBPOlab2.model.Parcel;
import com.example.RBPOlab2.model.Sender;
import com.example.RBPOlab2.model.Recipient;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ParcelService {

    private final Map<Long, Parcel> parcels = new HashMap<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    private final SenderService senderService;
    private final RecipientService recipientService;

    public ParcelService(SenderService senderService, RecipientService recipientService) {
        this.senderService = senderService;
        this.recipientService = recipientService;
    }

    public Parcel save(Parcel parcel) {
        if (parcel.getId() == null) {
            parcel.setId(idCounter.getAndIncrement());
        }

        if (parcel.getSender() != null && parcel.getSender().getId() != null) {
            Sender fullSender = senderService.findById(parcel.getSender().getId())
                    .orElseThrow(() -> new RuntimeException("Отправитель не найден с ID: " + parcel.getSender().getId()));
            parcel.setSender(fullSender);
        }

        if (parcel.getRecipient() != null && parcel.getRecipient().getId() != null) {
            Recipient fullRecipient = recipientService.findById(parcel.getRecipient().getId())
                    .orElseThrow(() -> new RuntimeException("Получатель не найден с ID: " + parcel.getRecipient().getId()));
            parcel.setRecipient(fullRecipient);
        }

        parcels.put(parcel.getId(), parcel);
        return parcel;
    }

    public List<Parcel> findAll() {
        return new ArrayList<>(parcels.values());
    }

    public Optional<Parcel> findById(Long id) {
        return Optional.ofNullable(parcels.get(id));
    }

    public Parcel update(Long id, Parcel parcel) {
        if (!parcels.containsKey(id)) {
            throw new RuntimeException("Посылка не найдена с id: " + id);
        }

        if (parcel.getSender() != null && parcel.getSender().getId() != null) {
            Sender fullSender = senderService.findById(parcel.getSender().getId())
                    .orElseThrow(() -> new RuntimeException("Отправитель не найден"));
            parcel.setSender(fullSender);
        }

        if (parcel.getRecipient() != null && parcel.getRecipient().getId() != null) {
            Recipient fullRecipient = recipientService.findById(parcel.getRecipient().getId())
                    .orElseThrow(() -> new RuntimeException("Получатель не найден"));
            parcel.setRecipient(fullRecipient);
        }

        parcel.setId(id);
        parcels.put(id, parcel);
        return parcel;
    }

    public void delete(Long id) {
        parcels.remove(id);
    }

    public List<Parcel> findByStatus(String status) {
        return parcels.values().stream()
                .filter(parcel -> status.equals(parcel.getStatus()))
                .toList();
    }

    public List<Parcel> findBySenderId(String  senderId) {
        return parcels.values().stream()
                .filter(parcel -> parcel.getSender() != null &&
                        senderId.equals(parcel.getSender().getId()))
                .toList();
    }

    public List<Parcel> findByRecipientId(String  recipientId) {
        return parcels.values().stream()
                .filter(parcel -> parcel.getRecipient() != null &&
                        recipientId.equals(parcel.getRecipient().getId()))
                .toList();
    }

    public Parcel updateStatus(Long id, String status) {
        Parcel parcel = findById(id)
                .orElseThrow(() -> new RuntimeException("Посылка не найдена с id: " + id));
        parcel.setStatus(status);
        parcels.put(id, parcel);
        return parcel;
    }

    public int count() {
        return parcels.size();
    }
}
