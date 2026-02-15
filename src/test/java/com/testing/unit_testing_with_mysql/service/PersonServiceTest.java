// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql.service;

import com.testing.unit_testing_with_mysql.entity.Person;
import com.testing.unit_testing_with_mysql.repository.PersonRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;   // Automatically injects mocked dependencies into the class under test.
import org.mockito.Mock;         // Creates a mock object for dependencies.
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat; // For fluent assertions
import static org.mockito.BDDMockito.given; // For defining mock behavior in BDD style
import static org.mockito.Mockito.verify;   // For verifying method calls

/**
 * This class tests PersonService using Mockito.
 *
 * @ExtendWith(MockitoExtension.class):
 * - Integrates Mockito with JUnit 5.
 * - Allows use of @Mock and @InjectMocks annotations.
 */
@ExtendWith(MockitoExtension.class)
class PersonServiceTest {

    /**
     * @Mock:
     * - Creates a mock PersonRepository.
     * - Prevents hitting a real database during tests.
     */
    @Mock
    private PersonRepository repository;

    /**
     * @InjectMocks:
     * - Creates a PersonService object.
     * - Automatically injects the mocked PersonRepository into it.
     */
    @InjectMocks
    private PersonService personService;

    /**
     * Test #1: Verify that getAllPerson() works correctly.
     *
     * Steps:
     * 1. Define mock behavior: repository.findAll() should return a list of two Person objects.
     * 2. Call personService.getAllPerson().
     * 3. Assert that the returned list is not null.
     * 4. Assert that the list size is 2.
     * 5. Verify that repository.findAll() was called once.
     */
    @Test
    void getAllPerson() {
        // Step 1: Define mock behavior
        Person person1 = new Person(1, "Rahul Sharma", "Delhi");
        Person person2 = new Person(2, "Anita Singh", "Mumbai");
        given(repository.findAll()).willReturn(List.of(person1, person2));

        // Step 2: Call service method
        List<Person> personList = personService.getAllPerson();

        // Step 3 & 4: Assertions
        assertThat(personList).isNotNull();
        assertThat(personList.size()).isEqualTo(2);

        // Step 5: Verify repository interaction
        verify(repository).findAll();
    }
}