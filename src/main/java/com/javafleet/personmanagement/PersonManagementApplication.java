package com.javafleet.personmanagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class PersonManagementApplication {

    public static void main(String[] args) {
        ApplicationContext ac= SpringApplication.run(PersonManagementApplication.class, args);
        for(String s:ac.getBeanDefinitionNames()){
            System.out.println(""+s);
        }
    }

}
