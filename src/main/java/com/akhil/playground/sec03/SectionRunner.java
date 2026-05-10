package com.akhil.playground.sec03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class SectionRunner {

    @SpringBootApplication(scanBasePackages = "com.akhil.playground.sec03.consumer")
    public static class Consumer {

        public static void main(String[] args) {

            SpringApplication.run(
                    Consumer.class,"--section=sec03",
                    "--config=01-consumer"
            );

        }
    }

    @SpringBootApplication(scanBasePackages = "com.akhil.playground.sec03.producer")
    public static class Producer {

        public static void main(String[] args) {

            SpringApplication.run(
                    Producer.class,"--section=sec03",
                    "--config=02-producer"
            );

        }
    }
}