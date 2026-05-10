package com.akhil.playground.oneToOne.producer;

import com.akhil.playground.oneToOne.dto.Order;
import com.akhil.playground.oneToOne.dto.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import java.util.function.Supplier;

@Configuration
public class ProducerApp<S> {

    private static final Logger log = LoggerFactory.getLogger(ProducerApp.class);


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
