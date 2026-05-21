package com.bank.digital.transaction;

import com.bank.digital.transaction.aspect.TransactionAspect;
import com.bank.digital.transaction.service.TransactionService;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Ss7Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(Ss7Bai1Application.class, args);
    }
@Bean
    public CommandLineRunner runner(TransactionService service) {
        return args -> {

        };
}
}
