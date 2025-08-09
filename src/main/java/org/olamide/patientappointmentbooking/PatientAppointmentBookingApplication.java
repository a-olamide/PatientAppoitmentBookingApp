package org.olamide.patientappointmentbooking;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.olamide.patientappointmentbooking.model.Patient;
import org.olamide.patientappointmentbooking.service.PatientService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.time.LocalDate;
import java.util.Comparator;

@SpringBootApplication
public class PatientAppointmentBookingApplication implements CommandLineRunner {

    private final PatientService patientService;

    public PatientAppointmentBookingApplication(PatientService patientService) {
        this.patientService = patientService;
    }
    public static void main(String[] args) {
        SpringApplication.run(PatientAppointmentBookingApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("Hello World\nWelcome to Patient Appointment Booking App");
//        Patient patient1 = new Patient(1,"Daniel","Agar","(641) 123-0009","dagar@m.as","1 N Street",
//                LocalDate.of(1987,1,19));
//        Patient patient2 = new Patient(1,"Ana","Smith","(641) 123-0009","asmith@m.as","1 N Street",
//                LocalDate.of(1948,12,5));
//        Patient patient3 = new Patient(1,"Marcus","Garvey","(123) 292-0018","dagar@m.as","4 East Avenue",
//                LocalDate.of(2001,9,8));
//
//        patientService.addPatient(patient1);
//        patientService.addPatient(patient2);
//        patientService.addPatient(patient3);
//
//        Patient patientNew = patientService.getPatientById(1);
//        patientNew.setAddress("2 N Street");
//        patientService.updatePatient(patientNew);

        var report = patientService.getAllPatients().stream()
                        .sorted(Comparator.comparing(Patient::getAddress).reversed()).toList();
        ObjectMapper mapper = new ObjectMapper();
        mapper.registerModule(new JavaTimeModule());
        String json = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(report);
        System.out.println("\nPatient Report");
        System.out.println(json + "\n");





    }
}
