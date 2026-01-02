// This is the package name. It tells Java where this file is located inside your project.
// In Spring Boot, we usually group files into packages like: controller, service, repository, dto, etc.
package com.pm.patientservice.service;

// These are import statements. They bring in classes from other parts of the project so we can use them here.
import com.pm.patientservice.dto.PatientRequestDTO;    // This is the class that holds patient input from the user (like name, email, etc.)
import com.pm.patientservice.dto.PatientResponseDTO;   // This class holds the patient info we want to send back in the API response
import com.pm.patientservice.mapper.PatientMapper;     // This is a helper class that converts between DTO and Entity (used for database)
import com.pm.patientservice.repository.PatientRepository; // This talks to the database. It is where we save, update, and get patients.
import org.springframework.stereotype.Service;          // This tells Spring that this class is a "Service" – it holds business logic
import java.util.List;                                  // We use this to work with lists of things, like a list of patients
import com.pm.patientservice.model.Patient;             // This is the Entity class – it maps to the actual table in the database

// This tells Spring Boot: "This is a Service class"
// Spring Boot will automatically create an object (called a bean) for this class so we can use it anywhere.
@Service
public class PatientService {

    // DECLARING A VARIABLE: patientRepository
    // This is a variable that stores the Repository object.
    // Repositories are used to perform actions on the database like save(), findAll(), delete(), etc.
    private final PatientRepository patientRepository;

    // CONSTRUCTOR
    // This constructor is called automatically when Spring creates the object of this class.
    // It receives a PatientRepository and saves it into the variable above, so we can use it in our methods.
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }

    // METHOD 1: getPatients()
    // This method returns a list of all patients from the database.
    // It is called by the Controller when someone hits an API like GET /patients
    public List<PatientResponseDTO> getPatients(){
        // First, get the list of Patient entities (raw data from DB)
        List<Patient> patients = patientRepository.findAll();

        // Then, convert each Patient into a PatientResponseDTO using a mapper.
        // This is like doing a for-loop: for every patient, turn it into a DTO.
        // .stream() means we are looping through the list (like a pipeline)
        // .map(PatientMapper::toDTO) means "convert each item using the toDTO() method"
        // .toList() puts everything back into a list
        return patients.stream().map(PatientMapper::toDTO).toList();
    }

    // METHOD 2: createPatient(PatientRequestDTO) - Handles conversions from DTOs to entities and
    // saves the entity to the database
    // This method is called when we want to save a new patient to the database.
    // It is called by the Controller when someone hits an API like POST /patients
    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        // STEP 1: Convert the input from DTO to Entity using the mapper.
        // This is needed because the database can only save Entity objects.
        Patient newPatient = patientRepository.save(PatientMapper.toModel(patientRequestDTO));

        // STEP 2: After saving, convert the saved Entity back into a DTO
        // This is done so we can return a clean, safe response to the user via the API
        return PatientMapper.toDTO(newPatient);
    }
}
