package com.akhil.playground.batchprocessing.producer;

import org.hibernate.validator.internal.util.logging.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.core.ProducerFactory;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

import static org.hibernate.validator.internal.util.logging.LoggerFactory.*;
@Configuration
public class ProducerConfig {

  private static final Logger log= org.slf4j.LoggerFactory.getLogger(ProducerConfig.class);

    @Bean
    public Supplier<String> producer()
    {
        var num=new AtomicInteger(0);

        return ()->{
            var msg1=" producer config () is producing events : "+ num.incrementAndGet();
            log.info("produced {} : ",msg1);
            return msg1;
        };
    }
}
