package com.akhil.playground.sec03.producer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Supplier;

@Configuration
public class Producer<S> {

    private static final Logger log = LoggerFactory.getLogger(Producer.class);


    @Bean
    public Supplier<String> producer()
    {
        var counter=new AtomicInteger(0);
        return ()->{
            var msg="msg"+counter.incrementAndGet();
            log.info("produed: {} ",msg);
            return msg;
        };
    }
}
