// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql.repository;

import com.testing.unit_testing_with_mysql.entity.Person;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;


import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

/**
 * This is a JPA repository test class for PersonRepository.
 *
 * @DataJpaTest:
 * - Boots up only the JPA components (entities, repositories).
 * - Does NOT load the full Spring Boot application context.
 * - Uses an in-memory database (like H2) by default.
 *
 * @AutoConfigureTestDatabase(replace = NONE):
 * - Prevents Spring Boot from replacing your database with an in-memory one.
 * - Ensures the test uses the configured database (e.g., MySQL).
 */
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class PersonRepositoryTest {

    // Injects the PersonRepository bean for testing.
    @Autowired
    private PersonRepository repository;

    /**
     * Test #1: Verify that existsById() works correctly.
     *
     * Steps:
     * 1. Create a new Person object (without an ID).
     * 2. Save it using repository.save().
     *    - This assigns an auto-generated ID.
     * 3. Call repository.existsById() with the saved ID.
     * 4. Assert that the result is true (the person exists in DB).
     */
    @Test
    public void testExistsById() {
        // Step 1: Create a new Person
        Person person = new Person(null, "Test Name", "City");

        // Step 2: Save the person (ID will be auto-generated)
        person = repository.save(person);

        // Step 3: Check if person exists by ID
        boolean exists = repository.existsById(person.getPersonId());

        // Step 4: Assert that the person exists
        assertThat(exists).isTrue();
    }
}