// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql.repository;

import com.testing.unit_testing_with_mysql.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * This is a Spring Data JPA repository interface for the Person entity.
 *
 * @JpaRepository<Person, Integer>:
 * - Provides CRUD (Create, Read, Update, Delete) operations for Person.
 * - The first generic type (Person) is the entity class.
 * - The second generic type (Integer) is the type of the primary key (personId).
 *
 * Spring Data JPA automatically generates implementations for common methods,
 * so you don’t need to write SQL queries for basic operations.
 */
public interface PersonRepository extends JpaRepository<Person, Integer> {

    /**
     * Custom query method:
     * - Checks if a Person exists by their ID.
     * - Spring Data JPA automatically generates the query based on the method name.
     *
     * Example usage:
     * personRepository.existsById(1); // returns true if a person with ID=1 exists
     */
    boolean existsById(Integer id);
}