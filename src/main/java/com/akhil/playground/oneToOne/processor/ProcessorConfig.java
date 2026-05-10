package com.akhil.playground.oneToOne.processor;

import com.akhil.playground.oneToOne.dto.Order;
import com.akhil.playground.oneToOne.dto.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;
import java.util.function.Function;

@Configuration
public class ProcessorConfig {

    private static final Logger log =
            LoggerFactory.getLogger(ProcessorConfig.class);

    @Bean
    public Function<Order, Payment> paymentProcessor() {

        return order -> {

            log.info("received order event is {}", order);

            Payment payment = new Payment(
                    UUID.randomUUID(),
                    order.getOrderId(),
                    order.getOrderType()
            );

            log.info("produced payment event is {}", payment);

            return payment;
        };

    }
}