package se.iths.antonia.personspringdatajpa.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import se.iths.antonia.personspringdatajpa.model.Person;
import se.iths.antonia.personspringdatajpa.model.Task;
import se.iths.antonia.personspringdatajpa.repository.PersonRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class PersonService {
    private PersonRepository personRepository;

    public PersonService(PersonRepository personRepository) {
        this.personRepository = personRepository;
    }

    public void addPerson(String firstName, String lastName, LocalDate dob, Double income
    ) {
        Person person = new Person(firstName, lastName, dob, income);
        personRepository.save(person);
    }

    public List<Person> showAllPersons() {
        return personRepository.findAll();
    }

    public boolean addTask(Integer id, String title) {
        Optional<Person> optionalPerson =
                personRepository.findById(id);
        if (optionalPerson.isEmpty()) {
            return false;
        } else {
            Person person = optionalPerson.get();
            Task task = new Task(title, person);
            person.addTask(task);
            personRepository.save(person);
            return true;
        }
    }


    public Optional<Person> showPerson(Integer id) {
        return personRepository.findPersonById(id);

    }

    public boolean deletePerson(Integer id) {
        if (personRepository.existsById(id)) {
            personRepository.deleteById(id);
            return true;
        } else {
            return false;
        }
    }
}
