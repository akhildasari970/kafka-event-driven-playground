package com.akhil.playground.oneToOne.consumer;

import com.akhil.playground.oneToOne.dto.Payment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class Consumer<S> {

    private static final Logger log= LoggerFactory.getLogger(Consumer.class);

//    @Bean
//    public Consumer<Payment>  stringConsumer(){
//       return this::logReceived;
//    }
//
//    private void logReceived(Object message){
//        log.info("received : {}", message);
//    }

    @Bean
    public java.util.function.Consumer<Payment> paymentConsumer()
    {

        return msg ->

                log.info("received :paymentConsumer()  {}", msg);
    }
}
