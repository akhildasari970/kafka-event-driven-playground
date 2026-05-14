package com.akhil.playground.batchprocessing.consumer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collector;

@Configuration
public class ConsumerConfig {

    private static final Logger log= LoggerFactory.getLogger(ConsumerConfig.class);

    @Bean
    public Consumer<List<String>> consumer()
    {
         return msg ->{

                 log.info("received :consumer()  {}",msg.size());
                 msg.forEach(log::info);

         };

    }

}
