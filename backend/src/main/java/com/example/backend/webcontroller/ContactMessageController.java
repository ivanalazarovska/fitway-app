package com.example.backend.webcontroller;


import com.example.backend.models.ContactMessage;
import com.example.backend.service.ContactMessageService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
@CrossOrigin(origins = "http://localhost:3000")
public class ContactMessageController {

    @Autowired
    private final ContactMessageService contactService;

    public ContactMessageController(ContactMessageService contactService) {
        this.contactService = contactService;
    }

    @PostMapping
    public ContactMessage sendMessage(@RequestBody ContactMessage message) {
        return contactService.saveMessage(message);
    }
}
