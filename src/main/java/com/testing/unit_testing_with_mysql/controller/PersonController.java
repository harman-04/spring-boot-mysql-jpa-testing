// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql.controller;

import com.testing.unit_testing_with_mysql.entity.Person;
import com.testing.unit_testing_with_mysql.service.PersonService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * This is a Spring Boot REST Controller called PersonController.
 *
 * @RestController:
 * - Marks this class as a REST controller.
 * - REST controllers return data (like JSON) instead of views (HTML pages).
 *
 * @RequiredArgsConstructor (from Lombok):
 * - Automatically generates a constructor with required arguments (final fields).
 * - Here, it generates a constructor for personService.
 */
@RestController
@RequiredArgsConstructor
public class PersonController {

    // Dependency: PersonService
    // Declared as final so it must be initialized in the constructor.
    private final PersonService personService;

    /**
     * Handles GET requests to "/persons".
     *
     * @GetMapping("/persons"):
     * - Maps HTTP GET requests at "/persons" to this method.
     *
     * ResponseEntity:
     * - Represents the full HTTP response (body + status code).
     * - Here, the body is a list of Person objects and the status is 200 (OK).
     *
     * Steps:
     * 1. Calls personService.getAllPerson() to fetch all Person records.
     * 2. Wraps the result in ResponseEntity.ok() to return with HTTP 200.
     *
     * @return ResponseEntity<List<Person>> - A JSON list of all persons.
     */
    @GetMapping("/persons")
    public ResponseEntity<List<Person>> getAllPersons() {
        return ResponseEntity.ok(personService.getAllPerson());
    }
}