package com.javafleet.personmanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Entity
@Table(name = "persons")
@Data
public class Person {
    //Primary Key
    @Id
    // Autoincrement 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Vorname darf nicht leer sein")
    @Column(nullable = false, length = 100)
    private String firstname;

    @NotBlank(message = "Nachname darf nicht leer sein")
    @Column(nullable = false, length = 100)
    private String lastname;

    @Email(message = "Email muss gültig sein")
    @Column(unique = true, length = 150)
    private String email;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "address_id")
    private Address address;

    // Konstruktoren
    public Person() {
        Address a=new Address();
        // JPA braucht einen Default-Konstruktor!
    }

    public Person(String firstname, String lastname) {
        this();
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public Person(String firstname, String lastname, String email) {
        this();
        this.firstname = firstname;
        this.lastname = lastname;
        this.email = email;
    }

//    // Getter und Setter
//    public Long getId() {
//        return id;
//    }
//
//    public void setId(Long id) {
//        this.id = id;
//    }
//
//    public String getFirstname() {
//        return firstname;
//    }
//
//    public void setFirstname(String firstname) {
//        this.firstname = firstname;
//    }
//
//    public String getLastname() {
//        return lastname;
//    }
//
//    public void setLastname(String lastname) {
//        this.lastname = lastname;
//    }
//
//    public String getEmail() {
//        return email;
//    }
//
//    public void setEmail(String email) {
//        this.email = email;
//    }
//
//    public Address getAddress() {
//        return address;
//    }
//
//    public void setAddress(Address address) {
//        this.address = address;
//    }
}
