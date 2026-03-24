package mk.ukim.finki.wp.laba;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class LabAApplication {

    public static void main(String[] args) {
        SpringApplication.run(LabAApplication.class, args);
    }

}
