package com.example.rabbitdemo.config;

import org.springframework.amqp.core.Queue;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String QUEUE = "miCola";

    @Bean
    public Queue queue() {
        return new Queue(QUEUE, false);
    }
}