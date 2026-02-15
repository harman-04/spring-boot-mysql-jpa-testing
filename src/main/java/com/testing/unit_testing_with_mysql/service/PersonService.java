// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql.service;

import com.testing.unit_testing_with_mysql.entity.Person;
import com.testing.unit_testing_with_mysql.repository.PersonRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * This is a Spring Service class called PersonService.
 *
 * @Service:
 * - Marks this class as a Spring-managed service bean.
 * - Service classes contain business logic (rules and operations).
 *
 * @RequiredArgsConstructor (from Lombok):
 * - Automatically generates a constructor with required arguments (final fields).
 * - Here, it generates a constructor for personRepository.
 */
@Service
@RequiredArgsConstructor
public class PersonService {

    // Dependency: PersonRepository
    // Declared as final so it must be initialized in the constructor.
    private final PersonRepository personRepository;

    /**
     * Retrieves all Person records from the database.
     *
     * @return List<Person> - A list of all persons stored in the database.
     *
     * Steps:
     * 1. Calls personRepository.findAll().
     * 2. Returns the list of Person objects.
     *
     * Example usage:
     * personService.getAllPerson(); // returns all rows from "person" table
     */
    public List<Person> getAllPerson() {
        return personRepository.findAll();
    }
}