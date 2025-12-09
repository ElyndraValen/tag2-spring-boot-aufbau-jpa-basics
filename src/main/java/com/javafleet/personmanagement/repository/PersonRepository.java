package com.javafleet.personmanagement.repository;

import com.javafleet.personmanagement.model.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PersonRepository extends JpaRepository<Person, Long> {

    // Spring Data JPA generiert die Implementierung automatisch!

    // Custom Query Methods (Optional)
    public Optional<Person> findByEmail(String email);
}
