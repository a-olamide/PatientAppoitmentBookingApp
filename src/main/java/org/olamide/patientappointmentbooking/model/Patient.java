package org.olamide.patientappointmentbooking.model;

import jdk.jfr.Enabled;
import lombok.*;

import java.time.LocalDate;
import java.time.Period;

@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Patient {
    private Integer id;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String email;
    private String address;
    private LocalDate dateOfBirth;

    public int getAge(){
        return Period.between(dateOfBirth, LocalDate.now()).getYears();
    }
}
