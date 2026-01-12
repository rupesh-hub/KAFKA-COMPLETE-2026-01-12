package com.alfarays;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/messages")
public class KafkaProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @GetMapping
    public String send() {
        kafkaTemplate.send("test-topic", "Test message");
        return "Message sent: Test message";
    }

    @GetMapping("/send")
    public RiderLocation riderLocation() {
        RiderLocation location = new RiderLocation(UUID.randomUUID().toString(), 123.0, 123.0);
        kafkaTemplate.send("new-topic", location);
        return location;
    }


}
