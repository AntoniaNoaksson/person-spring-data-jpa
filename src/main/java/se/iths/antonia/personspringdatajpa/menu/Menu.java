package se.iths.antonia.personspringdatajpa.menu;

import org.springframework.stereotype.Component;
import se.iths.antonia.personspringdatajpa.model.Person;
import se.iths.antonia.personspringdatajpa.model.Task;
import se.iths.antonia.personspringdatajpa.service.PersonService;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Component
public class Menu {
    private final PersonService personService;

    public Menu(PersonService personService) {
        this.personService = personService;
    }

    public void startMenu() {
        boolean start = true;
        while (start) {
            String menu = IO.readln("1.Lägg till en person \n" + "2.Visa alla personer\n" + "3.Lägg till en task\n" +
                    "4.Visa en specifik person \n" + "5.Ta bort en person\n" + "6.Avsluta\n" +
                    "Vänligen ange någon av de ovanstående valen: "
            );
            switch (menu) {
                case "1":
                    addPerson();
                    break;
                case "2":
                    showAllPersons();
                    break;
                case "3":
                    addTask();
                    break;
                case "4":
                    showPerson();
                    break;
                case "5":
                    deletePerson();
                    break;
                case "6":
                    IO.println("Avsluta programmet");
                    start = false;
                    break;
                default:
                    IO.println("Ogiltigt värde försök igen.");

            }
        }
    }

    private void addPerson() {
        IO.println("Lägg till en person");
        try {
            String firstName = IO.readln("Ange förnamn:");
            String lastName = IO.readln("Ange efternamn:");
            LocalDate dob = LocalDate.parse(IO.readln("Födelsedatum (ÅÅÅÅ-MM-DD):"));
            Double income = Double.parseDouble(IO.readln("Inkomst:"));
            personService.addPerson(firstName, lastName, dob, income);
            IO.println("Personen har sparats");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void showAllPersons() {
        IO.println("Visa alla personer");
        try {
            List<Person> personList = personService.showAllPersons();
            for (Person person : personList) {
                IO.println("Personuppgifter:\n" + "Id:" + person.getId() + "\n" + "Förnamn: " + person.getFirstName() + "\n" +
                        "Efternamn: " + person.getLastName() + "\n" + "Födelsedatum: " +
                        person.getDob() + "\n" + "Inkomst: " + person.getIncome() + "\n");
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void addTask() {
        IO.println("Lägg till en uppgift");
        Integer personId = Integer.valueOf(IO.readln("Ange id:t för personen som uppgiften ska gälla: "));
        String title = IO.readln("Ange uppgiftens titel: ");
        if (personService.addTask(personId, title)) {
            IO.println("Uppgiften har sparats");
        } else {
            IO.println("Personen finns inte och kan därför inte tilldelas någon uppgift");
        }
    }

    private void showPerson() {
        IO.println("Visa en specifik person");
        Integer personId = Integer.valueOf(IO.readln("Ange id:t för personen du vill visa"));
        Optional<Person> optionalPerson = personService.showPerson(personId);
        if (optionalPerson.isPresent()) {
            Person person = optionalPerson.get();
            IO.println(person);
            if (person.getTaskList().isEmpty()) {
                IO.println("Personen du söker saknar uppgifter");
            } else {
                IO.println("Uppgifter: \n");
                for (Task task : person.getTaskList()) {
                    IO.println(task.getTitle());
                }
            }

        } else {
            IO.println("Personen finns inte med i vårat register");
        }
    }

    private void deletePerson() {
        IO.println("Ta bort en person");
        Integer deletePerson = Integer.valueOf(IO.readln("Ange id:t på personen du vill ta bort:"));
        if (personService.deletePerson(deletePerson)) {
            IO.println("Personen togs bort");
        } else {
            IO.println("Personen fanns inte i vårt register");
        }
    }
}
