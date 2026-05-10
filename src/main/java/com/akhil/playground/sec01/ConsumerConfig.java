package com.akhil.playground.sec01;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class ConsumerConfig {

    private static final Logger log= LoggerFactory.getLogger(ConsumerConfig.class);

    @Bean
    public Consumer<String> consumer()
    {
        return msg -> log.info("received :consumer()  {}", msg);
    }

    @Bean
    public Consumer<String> firstConsumer()
    {
        return msg1 -> log.info("received : firstConsumer(){}", msg1);
    }


}
