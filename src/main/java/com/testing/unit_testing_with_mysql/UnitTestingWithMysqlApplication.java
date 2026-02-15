// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * This is the main entry point of your Spring Boot application.
 *
 * @SpringBootApplication:
 * - A convenience annotation that combines:
 *   1. @Configuration → Marks this class as a source of bean definitions.
 *   2. @EnableAutoConfiguration → Automatically configures Spring based on dependencies.
 *   3. @ComponentScan → Scans for Spring components (like @Entity, @Repository, @Service, @Controller).
 *
 * This means you don’t need to manually configure most things — Spring Boot does it for you.
 */
@SpringBootApplication
public class UnitTestingWithMysqlApplication {

    /**
     * The main method is the starting point of any Java application.
     *
     * SpringApplication.run():
     * - Boots up the Spring application.
     * - Starts the embedded server (like Tomcat).
     * - Initializes all beans and configurations.
     *
     * @param args - Command-line arguments (not usually needed for basic apps).
     */
    public static void main(String[] args) {
        SpringApplication.run(UnitTestingWithMysqlApplication.class, args);
    }
}