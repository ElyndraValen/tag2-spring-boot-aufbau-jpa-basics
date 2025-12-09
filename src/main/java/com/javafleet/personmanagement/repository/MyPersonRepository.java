/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.javafleet.personmanagement.repository;

import com.javafleet.personmanagement.model.Person;
import org.springframework.data.repository.CrudRepository;

/**
 *
 * @author trainer
 */
public interface MyPersonRepository extends CrudRepository<Person, Long>{
    
}
