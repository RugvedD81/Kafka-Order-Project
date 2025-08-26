package com.example;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @KafkaListener(topics = "payment-completed",groupId = "notification-group")
    public void consumePayment(String message){
        System.out.println("Notification Service -> Sending Email: "+ message);
    }
}
