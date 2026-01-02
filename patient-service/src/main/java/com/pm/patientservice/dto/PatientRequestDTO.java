// This line tells Java the folder path (called a "package") where this file lives.
// It helps organize our code. In Spring Boot, each package usually represents a layer (like controller, service, dto, model, etc.)
package com.pm.patientservice.dto;

// This imports a "validation group" we will use later.
// Validation groups are a Spring Boot feature used to apply some rules only during certain actions (like create vs update).
//import com.pm.patientservice.dto.validator.CreatePatientValidationGroup;

// These imports bring in special validation rules from Jakarta Validation (also used in Spring Boot).
// These rules help us check that the user's input is correct (like name shouldn't be empty, email should be valid).
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// CLASS START
// This class is called a **DTO** – Data Transfer Object.
// It's a plain Java class that carries data between parts of the system (e.g., from frontend to backend or service to DB).
// This DTO is used when someone sends a **request to create or update a patient**.
public class PatientRequestDTO {

    // --- VARIABLE 1: name ---
    // This is a **private variable** called "name" of type String.
    // It stores the patient's name. "private" means only code inside this class can directly access it.
    // @NotBlank means the name cannot be empty ("" or null)
    // @Size limits the name length to max 100 characters
    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    // --- VARIABLE 2: email ---
    // Stores patient's email. Same rules: cannot be blank, and it must be in email format (like abc@example.com).
    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    // --- VARIABLE 3: address ---
    // Stores patient's home address. It also cannot be empty.
    @NotBlank(message = "Address is required")
    private String address;

    // --- VARIABLE 4: dateOfBirth ---
    // Stores the patient's date of birth as a string. Example: "2000-01-01"
    @NotBlank(message = "Date of birth is required")
    private String dateOfBirth;

    // --- VARIABLE 5: registeredDate ---
    // This is required only when a new patient is being created.
    // We apply this only during create using "CreatePatientValidationGroup"
    @NotNull(message = "Registered date is required")
    //@NotBlank(groups = CreatePatientValidationGroup.class, message = "Registered date is required")
    private String registeredDate;

    // ---- GETTERS and SETTERS below ----
    // These are **methods** used to get and set values for the private variables above.
    // In Java, this is part of **Encapsulation** in OOP – we hide the variables and expose only safe access.

    // --- GETTER for name ---
    public @NotBlank(message = "Name is required") @Size(max = 100, message = "Name cannot exceed 100 characters") String getName() {
        return name; // returns the current value of the "name" variable
    }

    // --- SETTER for name ---
    public void setName(
            @NotBlank(message = "Name is required") @Size(max = 100, message = "Name cannot exceed 100 characters") String name) {
        this.name = name; // sets the new value to the "name" variable
    }

    // --- GETTER for email ---
    public @NotBlank(message = "Email is required") @Email(message = "Email should be valid") String getEmail() {
        return email;
    }

    // --- SETTER for email ---
    public void setEmail(
            @NotBlank(message = "Email is required") @Email(message = "Email should be valid") String email) {
        this.email = email;
    }

    // --- GETTER for address ---
    public @NotBlank(message = "Address is required") String getAddress() {
        return address;
    }

    // --- SETTER for address ---
    public void setAddress(
            @NotBlank(message = "Address is required") String address) {
        this.address = address;
    }

    // --- GETTER for dateOfBirth ---
    public @NotBlank(message = "Date of birth is required") String getDateOfBirth() {
        return dateOfBirth;
    }

    // --- SETTER for dateOfBirth ---
    public void setDateOfBirth(
            @NotBlank(message = "Date of birth is required") String dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    // --- GETTER for registeredDate ---
    // No validation here because this is only required during creation (using validation groups)
    public String getRegisteredDate() {
        return registeredDate;
    }

    // --- SETTER for registeredDate ---
    public void setRegisteredDate(String registeredDate) {
        this.registeredDate = registeredDate;
    }

} // END OF CLASS
