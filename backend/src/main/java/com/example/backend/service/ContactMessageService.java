package com.example.backend.service;


import com.example.backend.models.ContactMessage;
import java.util.List;

public interface ContactMessageService {

    // Зачувување на нова порака
    ContactMessage saveMessage(ContactMessage message);

    // Преземање на сите пораки (за admin)
    List<ContactMessage> getAllMessages();
}
