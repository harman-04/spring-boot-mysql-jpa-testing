// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * This is a Spring Boot test class.
 *
 * @SpringBootTest:
 * - Boots up the full Spring application context for testing.
 * - Loads all beans, configurations, and environment settings.
 * - Useful for integration testing (testing how components work together).
 */
@SpringBootTest
class UnitTestingWithMysqlApplicationTests {

    /**
     * This test checks if the Spring application context loads successfully.
     *
     * If the context fails to start (due to misconfiguration, missing beans, etc.),
     * this test will fail.
     *
     * It’s a basic "smoke test" to ensure the application wiring is correct.
     */
    @Test
    void contextLoads() {
        // No logic needed here.
        // If the application context starts without errors, the test passes.
    }
}