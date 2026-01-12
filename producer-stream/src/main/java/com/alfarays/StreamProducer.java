package com.alfarays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;
import java.util.function.Supplier;

@Configuration
public class StreamProducer {

    @Bean
    public Supplier<RiderLocation> riderLocationSupplier() { // Supplier = continuous produce of message
        return () -> {
            RiderLocation location = new RiderLocation(UUID.randomUUID().toString(), 16.7, 14.3);
            System.out.println("Sending: " + location);
            return location;
        };
    }

}
