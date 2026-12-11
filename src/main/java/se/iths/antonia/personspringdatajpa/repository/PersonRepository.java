package se.iths.antonia.personspringdatajpa.repository;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import se.iths.antonia.personspringdatajpa.model.Person;

import java.util.Optional;

public interface PersonRepository extends JpaRepository<Person, Integer> {

    @EntityGraph(attributePaths = "taskList")
    Optional<Person> findPersonById(Integer id);
}
