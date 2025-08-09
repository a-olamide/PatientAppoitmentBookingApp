package org.olamide.patientappointmentbooking.repository.impl;

import org.olamide.patientappointmentbooking.model.Patient;
import org.olamide.patientappointmentbooking.repository.PatientRepository;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public class PatientRepositoryImpl implements PatientRepository {
    private final JdbcClient jdbcClient;

    public PatientRepositoryImpl(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Override
    public List<Patient> findAllProducts() {
        var sqlQuery = "select * from patients";
        return jdbcClient.sql(sqlQuery)
                .query(Patient.class)
                .list();
    }

    @Override
    public Patient findPatientById(int id) {
        var sqlQuery = "select * from patients where id = ?";
        return jdbcClient.sql(sqlQuery)
                .param(id)
                .query(Patient.class).single();
    }

    @Override
    public int addPatient(Patient patient) {
        return jdbcClient.sql("INSERT INTO patients (firstName, lastName, phoneNumber, email, address, dateOfBirth) VALUES(?, ?, ?, ?, ?, ? )")
                .params(List.of(patient.getFirstName(), patient.getLastName(), patient.getPhoneNumber(), patient.getEmail(), patient.getAddress(), patient.getDateOfBirth()))
                .update();
    }

    @Override
    public int updatePatient(Patient patient) {
        return jdbcClient.sql("update patients set firstName = ?, set lastName = ?, set phoneNumber = ?, set email = ?, set address = ?, set dateOfBirth = ? where id = ?")
                .params(List.of(patient.getFirstName(), patient.getLastName(), patient.getPhoneNumber(), patient.getEmail(), patient.getAddress(), patient.getDateOfBirth(), patient.getId()))
                .update();
    }

    @Override
    public int deletePatient(Patient patient) {
        return jdbcClient.sql("DELETE FROM patients WHERE id = ?")
                .param(patient.getId())
                .update();
    }
}
