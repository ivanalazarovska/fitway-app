package com.example.backend.models.scheduler;

import com.example.backend.models.User;
import com.example.backend.repository.UserRepository;
import com.example.backend.service.EmailService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.util.List;


@Component
public class MotivationScheduler {

    private final EmailService emailService;
    private final UserRepository userRepository;

    public MotivationScheduler(EmailService emailService, UserRepository userRepository) {
        this.emailService = emailService;
        this.userRepository = userRepository;
    }

    @Scheduled(cron = "0 0 8 1 * ?") // Секој 1-ви ден од месецот во 08:00
    public void sendFrequentMotivation() {
        List<User> users = userRepository.findAll();
        for (User user : users) {
            String email = user.getEmail();
            if (email != null && !email.isEmpty()) {

                String message = "Hey " + user.getName() + "!  Remember, every small step counts. Keep moving and stay healthy today!";
                emailService.sendMotivationEmail(email, message);
            } else {
                System.out.println("Skipping user " + user.getUsername() + " due to missing email.");
            }
        }
    }


}
