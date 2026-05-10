package com.akhil.playground.oneToOne;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

public class SectionRunner {

    @SpringBootApplication(
            scanBasePackages =
                    "com.akhil.playground.oneToOne.consumer"
    )
    public static class Consumer {

        public static void main(String[] args) {

            SpringApplication.run(
                    Consumer.class,
                    "--section=oneToOne",
                    "--config=03-consumer"
            );

        }
    }

    @SpringBootApplication(
            scanBasePackages =
                    "com.akhil.playground.oneToOne.processor"
    )
    public static class Processor {

        public static void main(String[] args) {

            SpringApplication.run(
                    Processor.class,
                    "--section=oneToOne",
                    "--config=02-payment-processor"
            );

        }
    }

    @SpringBootApplication(
            scanBasePackages =
                    "com.akhil.playground.oneToOne.producer"
    )
    public static class Producer {

        public static void main(String[] args) {

            SpringApplication.run(
                    Producer.class,
                    "--section=oneToOne",
                    "--config=01-producer"
            );

        }
    }

}