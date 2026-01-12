package com.alfarays;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class StreamConsumer {

    @Bean
    public Consumer<RiderLocation> riderLocationConsumer() {
        return location -> System.out.println("Received: "+ location);
    }

}
