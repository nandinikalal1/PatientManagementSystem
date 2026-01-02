// PACKAGE: Think of this like a folder. It organizes the code.
package com.pm.patientservice.model;

// IMPORTS: We bring helpful tools from libraries to do things like connect to a database and validate data.
import jakarta.persistence.Column; // Used to customize database columns (like making them unique)
import jakarta.persistence.Entity; // Tells Spring this class is a database table
import jakarta.persistence.GeneratedValue; // Automatically generates ID values
import jakarta.persistence.GenerationType; // Defines how the ID should be generated
import jakarta.persistence.Id; // Marks a variable as the Primary Key
import jakarta.validation.constraints.Email; // Checks if a value is a valid email
import jakarta.validation.constraints.NotNull; // Makes sure the value is not null
import java.time.LocalDate; // Used to store a date (like a birthday)
import java.util.UUID; // Used to generate a unique ID

// CLASS: This is a blueprint to create Patient objects.
// @Entity tells Spring Boot this class should become a table in the database.
@Entity
public class Patient {

    // ------------------------- VARIABLES (also called FIELDS) -------------------------
    // All variables below are declared as private, meaning they are hidden and protected (Encapsulation).
    // They are not initialized here — just declared (space is reserved for them).
    // Their values will be set later using setter methods.

    @Id // This marks this field as the primary key in the database.
    @GeneratedValue(strategy = GenerationType.AUTO) // Spring will generate this ID for us automatically.
    private UUID id; // DECLARATION: Variable to store a unique ID for the patient. Value set later.

    @NotNull // Validation: name must be present
    private String name; // DECLARATION: Stores the name of the patient. Value set using setter.

    @NotNull
    @Email
    @Column(unique = true) // Makes sure no two patients can have the same email
    private String email; // DECLARATION: Stores email address. Must be valid format. Set later.

    @NotNull
    private String address; // DECLARATION: Stores where the patient lives.

    @NotNull
    private LocalDate dateOfBirth; // DECLARATION: Stores patient's birth date.

    @NotNull
    private LocalDate registeredDate; // DECLARATION: Stores date when the patient was added to the system.

    // ------------------------- GETTER AND SETTER METHODS -------------------------
    // These methods are used to read (get) and change (set) the private variables.
    // This follows the OOP principle of Encapsulation — keeping variables private and exposing only safe access.

    // GETTER for ID (returns the current value of 'id')
    public UUID getId() {
        return id; // Reading value — no initialization here
    }

    // SETTER for ID (sets a new value to 'id')
    public void setId(UUID id) {
        this.id = id; // INITIALIZATION: Assigning value to variable 'id'
    }

    // GETTER for name
    public @NotNull String getName() {
        return name; // Reading value
    }

    // SETTER for name
    public void setName(@NotNull String name) {
        this.name = name; // INITIALIZATION: Assigning value to 'name'
    }

    // GETTER for email
    public @NotNull @Email String getEmail() {
        return email; // Reading value
    }

    // SETTER for email
    public void setEmail(@NotNull @Email String email) {
        this.email = email; // INITIALIZATION: Assigning value to 'email'
    }

    // GETTER for address
    public @NotNull String getAddress() {
        return address; // Reading value
    }

    // SETTER for address
    public void setAddress(@NotNull String address) {
        this.address = address; // INITIALIZATION: Assigning value to 'address'
    }

    // GETTER for date of birth
    public @NotNull LocalDate getDateOfBirth() {
        return dateOfBirth; // Reading value
    }

    // SETTER for date of birth
    public void setDateOfBirth(@NotNull LocalDate dateOfBirth) {
        this.dateOfBirth = dateOfBirth; // INITIALIZATION: Assigning value to 'dateOfBirth'
    }

    // GETTER for registered date
    public @NotNull LocalDate getRegisteredDate() {
        return registeredDate; // Reading value
    }

    // SETTER for registered date
    public void setRegisteredDate(@NotNull LocalDate registeredDate) {
        this.registeredDate = registeredDate; // INITIALIZATION: Assigning value to 'registeredDate'
    }

}
