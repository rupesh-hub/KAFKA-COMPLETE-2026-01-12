package com.alfarays;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.KafkaOperations;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

/**
 * Creating kafka topic  using Java code configuration
 */
@Configuration
public class KafkaTopicConfiguration {

    @Bean
    public DefaultErrorHandler errorHandler(KafkaOperations<Object, Object> template) {
        // If a message fails, try 3 times, then send to "test-topic.DLT"
        return new DefaultErrorHandler(
                new DeadLetterPublishingRecoverer(template),
                new FixedBackOff(1000L, 3)
        );
    }

    @Bean
    public NewTopic createTopic() {
        return new NewTopic("new-topic", 3, (short) 1);
    }

}
