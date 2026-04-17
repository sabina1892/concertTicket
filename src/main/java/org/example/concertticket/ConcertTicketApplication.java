package org.example.concertticket;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ConcertTicketApplication {

    public static void main(String[] args) {
        SpringApplication.run(ConcertTicketApplication.class, args);
    }

}
