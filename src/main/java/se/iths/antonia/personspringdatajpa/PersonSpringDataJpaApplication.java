package se.iths.antonia.personspringdatajpa;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import se.iths.antonia.personspringdatajpa.menu.Menu;

@SpringBootApplication
public class PersonSpringDataJpaApplication implements CommandLineRunner {
    private final Menu menu;

    public PersonSpringDataJpaApplication(Menu menu) {
        this.menu = menu;
    }

    public static void main(String[] args) {
        SpringApplication.run(PersonSpringDataJpaApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        menu.startMenu();
    }
}

