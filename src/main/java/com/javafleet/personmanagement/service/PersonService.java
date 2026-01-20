package com.javafleet.personmanagement.service;

import com.javafleet.personmanagement.model.Address;
import com.javafleet.personmanagement.repository.MyPersonRepository;
import com.javafleet.personmanagement.model.Person;
import com.javafleet.personmanagement.repository.PersonRepository;
import java.util.ArrayList;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;

@Service
@Transactional
@RequiredArgsConstructor
public class PersonService {

    // private List<Person> listPerson;
    private final PersonRepository personRepository;
    private final MyPersonRepository mypersonRepository;

//    @Autowired
//    public PersonService(PersonRepository personRepository, MyPersonRepository mpr) {
//        this.personRepository = personRepository;
//        this.mypersonRepository = mpr;
//        //listPerson = new ArrayList<>();
//    }

    // Alle Personen abrufen
    public List<Person> getAllPersons() {
        Faker f = new Faker(Locale.GERMAN);
        if (personRepository.count() == 0) {
            for (int i = 0; i < 100; i++) {
                Person p = new Person(f.name().firstName(), f.name().lastName());
                p.setEmail(p.getFirstname() + "." + p.getLastname() + "@" + f.internet().domainName() + f.internet().domainSuffix());
                Address a=new Address(f.address().streetName(), f.address().cityName(), f.address().zipCode(), f.address().country());
                p.setAddress(a);
                personRepository.save(p);
                //listPerson.add(p);
            }
        }
        List<Person> lp=(List<Person>) personRepository.findAll();
        
        return lp;
    }

    // Person by ID abrufen
    public Optional<Person> getPersonById(Long id) {
        return personRepository.findById(id);
    }

    // Person erstellen
    public Person createPerson(Person person) {
       
        // Hier könnte Business-Logik stehen
        // z.B. Email-Duplikat-Check, Validierung, etc.
        return personRepository.save(person);
    }

    // Person aktualisieren
    public Person updatePerson(Long id, Person personDetails) {
        Person person = personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Person not found with id " + id));

        person.setFirstname(personDetails.getFirstname());
        person.setLastname(personDetails.getLastname());
        person.setEmail(personDetails.getEmail());

        if (personDetails.getAddress() != null) {
            person.setAddress(personDetails.getAddress());
        }

        return personRepository.save(person);
    }

    // Person löschen
    public void deletePerson(Long id) {
        personRepository.deleteById(id);
    }
}
