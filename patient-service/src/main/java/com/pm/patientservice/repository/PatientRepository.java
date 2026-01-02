// This line defines the "package" or folder this file belongs to.Packages help organize Java files into logical groups.
package com.pm.patientservice.repository;
// We are importing the Patient class, which is a Java class marked as @Entity. This tells Spring Boot which data type we are saving in the database.
import com.pm.patientservice.dto.PatientResponseDTO;
import com.pm.patientservice.model.Patient;
// We are importing UUID (a type of ID) that is used as the primary key for Patient.UUID is used to uniquely identify each record in the database.
import java.util.List;
import java.util.UUID;
// This import brings in JpaRepository — a special Spring Data interface. It provides ready-to-use database methods like save(), findById(), delete(), etc.
import org.springframework.data.jpa.repository.JpaRepository;
// This annotation tells Spring Boot: "This interface is a Repository component.It makes Spring auto-detect and manage this file for database work.
import org.springframework.stereotype.Repository;
// This is the main part: the repository interface. We're creating an interface (a kind of blueprint or rulebook) called PatientRepository.
@Repository
public interface PatientRepository extends JpaRepository<Patient, UUID> {
    //boolean existsByEmail(String email);
   // boolean existsByEmailAndIdNot(String email, UUID id);
// WHAT DOES THIS INTERFACE DO?
    // It tells Spring:"I want to work with Patient entities""The ID for each patient is of type UUID"
    // "Please generate all the basic methods like: save(), findById(), findAll(), deleteById()"
    // Spring Boot + JPA will automatically generate all those methods behind the scenes.You do NOT need to write any SQL or code for them — it's done for you.
    // You can also add custom methods like below...
    // CUSTOM METHOD 1:Checks if a patient already exists in the database with a given email.Used when registering or updating a patient to make sure emails are not repeated.existsByEmail(String email);Spring will automatically generate a query like:"SELECT COUNT(*) FROM patients WHERE email = ?" and return true or false based on whether any record is found.
    // CUSTOM METHOD 2: Checks if another patient (with a different ID) already has the same email.This is useful when updating an existing patient’s info.We want to make sure no one else has this email, but allow the current patient to keep their own.boolean existsByEmailAndIdNot(String email, UUID id);
    // Spring generates a query like:
    // "SELECT COUNT(*) FROM patients WHERE email = ? AND id != ?"It helps ensure unique emails across different patient records during update.
}
