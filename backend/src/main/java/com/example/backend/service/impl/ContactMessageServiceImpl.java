package com.example.backend.service.impl;



import com.example.backend.models.ContactMessage;
import com.example.backend.repository.ContactMessageRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.example.backend.models.ContactMessage;
import com.example.backend.repository.ContactMessageRepository;
import com.example.backend.service.ContactMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ContactMessageServiceImpl implements ContactMessageService {

    @Autowired
    private final ContactMessageRepository contactRepo;

    public ContactMessageServiceImpl(ContactMessageRepository contactRepo) {
        this.contactRepo = contactRepo;
    }

    @Override
    public ContactMessage saveMessage(ContactMessage message) {
        return contactRepo.save(message);
    }

    @Override
    public List<ContactMessage> getAllMessages() {
        return contactRepo.findAll();
    }
}

