package com.akhil.playground.sec03.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Consumer<S> {

    private static final Logger log= LoggerFactory.getLogger(Consumer.class);

    @Bean
    public java.util.function.Consumer<String> consumer()
    {
        return msg -> log.info("received :consumer()  {}", msg);
    }
}
