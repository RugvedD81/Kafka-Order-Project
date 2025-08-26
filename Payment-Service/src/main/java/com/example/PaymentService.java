package com.example;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final KafkaTemplate<String,String> kafkaTemplate;

    public PaymentService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @KafkaListener(topics = "order-topic", groupId = "payment-group")
    public void consumeOrder(String order){
        System.out.println("Payment Service -> Processing order"+order);

        String paymentEvent="Payment completed for order"+order;
        kafkaTemplate.send("payment-completed",paymentEvent);
        System.out.println("Payment Service -> Published: "+paymentEvent);
    }
}
