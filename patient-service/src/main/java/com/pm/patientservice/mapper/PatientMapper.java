// This line defines the package for the class, organizing it within the project structure.
package com.pm.patientservice.mapper;

// Import statements bring in necessary classes from other packages.
// These are required for the code to recognize and use the specified classes.
import com.pm.patientservice.dto.PatientResponseDTO; // DTO for sending patient data to the client.
import com.pm.patientservice.dto.PatientRequestDTO;  // DTO for receiving patient data from the client.
import com.pm.patientservice.model.Patient;          // Entity representing the patient in the database.
import java.time.LocalDate;                          // Class for handling date values without time.

// This is a utility class that provides methods to convert between Patient entities and DTOs.
// It's not a Spring-managed component because it doesn't need to be injected or managed by Spring's IoC container.
public class PatientMapper {

    // This method converts a Patient entity (from the database) to a PatientResponseDTO (for the client).
    // It's static because it doesn't rely on any instance variables of the class.
    public static PatientResponseDTO toDTO(Patient patient) {
        // Create a new instance of PatientResponseDTO to hold the data to be sent to the client.
        PatientResponseDTO patientResponseDTO = new PatientResponseDTO();

        // Set the ID in the DTO by converting the entity's ID to a string.
        // This is useful if the client expects the ID as a string.
        patientResponseDTO.setId(patient.getId().toString());
        // Set the patient's properties in the DTO.
        patientResponseDTO.setName(patient.getName());
        patientResponseDTO.setAddress(patient.getAddress());
        patientResponseDTO.setEmail(patient.getEmail());
        patientResponseDTO.setDateOfBirth(patient.getDateOfBirth().toString());
        // we l not use patient registered date
        // Return the populated DTO to be sent as a response to the client.
        return patientResponseDTO;
    }

    // This method converts a PatientRequestDTO (received from the client) to a Patient entity (for the database).
    // It's static because it doesn't rely on any instance variables of the class.
    public static Patient toModel(PatientRequestDTO patientRequestDTO) {
        // Create a new instance of Patient to hold the data to be saved in the database.
        Patient patient = new Patient();

        // Set the patient's properties in the entity using the value from the DTO.
      patient.setName(patientRequestDTO.getName());
      patient.setAddress(patientRequestDTO.getAddress());
      patient.setEmail(patientRequestDTO.getEmail());
        // Convert the date of birth from a string to a LocalDate and set it in the entity.
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        // Convert the registered date from a string to a LocalDate and set it in the entity.
        patient.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));
        // Return the populated entity to be saved in the database.
        return patient;
    }
}
