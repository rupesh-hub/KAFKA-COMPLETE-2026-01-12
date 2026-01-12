package com.alfarays;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class KafkaConsumer {

    @KafkaListener(topics = "test-topic", groupId = "test-group")
    public void listen(String message) {
        System.out.println("Received message: "+ message);
    }

    @KafkaListener(topics = "new-topic", groupId = "new-group")
    public void riderLocation(RiderLocation location) {
        System.out.println("Received message: "+ location);
    }
}
