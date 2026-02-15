// This line declares the package where this file belongs.
// Packages are like folders that organize related classes together.
package com.testing.unit_testing_with_mysql.entity;

import jakarta.persistence.*;   // JPA annotations for mapping Java classes to database tables.
import lombok.AllArgsConstructor; // Lombok annotation to generate a constructor with all fields.
import lombok.Data;              // Lombok annotation to generate getters, setters, toString, equals, hashCode.
import lombok.NoArgsConstructor; // Lombok annotation to generate a no-argument constructor.

/**
 * This is a JPA entity class called Person.
 *
 * @Entity:
 * - Marks this class as a JPA entity (a table in the database).
 * - Hibernate will map this class to a database table.
 *
 * @Table(name = "person"):
 * - Specifies the table name in the database as "person".
 *
 * Lombok annotations:
 * - @Data → Generates getters, setters, toString, equals, and hashCode automatically.
 * - @AllArgsConstructor → Generates a constructor with all fields.
 * - @NoArgsConstructor → Generates a no-argument constructor.
 */
@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "person")
public class Person {

    /**
     * @Id:
     * - Marks this field as the primary key of the table.
     *
     * @GeneratedValue(strategy = GenerationType.IDENTITY):
     * - Auto-generates the primary key value using the database identity column.
     * - Commonly used for auto-incrementing IDs in MySQL.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer personId;

    /**
     * Person's name.
     * This will be mapped to a column in the "person" table.
     */
    private String personName;

    /**
     * Person's city.
     * This will be mapped to a column in the "person" table.
     */
    private String personCity;
}