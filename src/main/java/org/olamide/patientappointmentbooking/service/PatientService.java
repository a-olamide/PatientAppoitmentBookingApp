package org.olamide.patientappointmentbooking.service;

import org.olamide.patientappointmentbooking.model.Patient;
import org.olamide.patientappointmentbooking.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatientService {
    private final PatientRepository patientRepository;
    public PatientService(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }
    public List<Patient> getAllPatients() {
        return patientRepository.findAllProducts();
    }
    public Patient getPatientById(int id) {
        return patientRepository.findPatientById(id);
    }
    public boolean addPatient(Patient patient) {
        return patientRepository.addPatient(patient)> 0;
    }
    public boolean updatePatient(Patient patient) {
        return patientRepository.updatePatient(patient)> 0;
    }
    public boolean deletePatient(Patient patient) {
        return patientRepository.deletePatient(patient)> 0;
    }
}
