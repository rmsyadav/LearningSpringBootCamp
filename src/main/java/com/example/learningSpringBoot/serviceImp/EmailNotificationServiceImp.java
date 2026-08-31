package com.example.learningSpringBoot.serviceImp;

import com.example.learningSpringBoot.service.NotificationService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;

@Service
@Profile({"prod", "qa"})
public class EmailNotificationServiceImp implements NotificationService {

    @Value("${notification.message}")
    private String message;

                                    @Override
    public void sendStudentCreatedMessage(String studentName) {
        System.out.println(message + studentName);
    }
}
