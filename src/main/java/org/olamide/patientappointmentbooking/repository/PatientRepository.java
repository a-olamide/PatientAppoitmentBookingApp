package org.olamide.patientappointmentbooking.repository;

import org.olamide.patientappointmentbooking.model.Patient;

import java.util.List;

public interface PatientRepository {
    List<Patient> findAllProducts();
    Patient findPatientById(int id);
    int addPatient(Patient patient);
    int updatePatient(Patient patient);
    int deletePatient(Patient patient);
}
