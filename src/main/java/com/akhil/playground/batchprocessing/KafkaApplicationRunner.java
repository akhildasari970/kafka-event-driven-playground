package com.akhil.playground.batchprocessing;

import com.akhil.playground.sec03.SectionRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

public class KafkaApplicationRunner {

    @SpringBootApplication(scanBasePackages="com.akhil.playground.batchprocessing.consumer")
    public static class ConsumerClass {
        public static void main(String[] args) {

            SpringApplication.run(
                    KafkaApplicationRunner.ConsumerClass.class,"--section=batchprocessing",
                    "--config=consumer"
            );
        }
    }


    @SpringBootApplication(scanBasePackages="com.akhil.playground.batchprocessing.producer")
    public static class ProducerClass {
        public static void main(String[] args) {

            SpringApplication.run(
                    KafkaApplicationRunner.ProducerClass.class,"--section=batchprocessing",
                    "--config=producer"
            );
        }
    }
}
