package com.app.springcrud.Entities;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

import javax.persistence.*;
import javax.sql.rowset.serial.SerialBlob;
import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String employeeName;
    private String employeeEmail;
    private String employeeDob;
    private String employeePhone;
    private String employeeCountry;
    private String employeeGender;
    @Lob
    @Column(name = "employee_picture")
    private byte[] employeePicture;
//    @Lob
//    @Column(name = "employee_picture", nullable = true)
//    @JsonDeserialize(using = Base64ImageDeserializer.class)
//    private byte[] employeePicture;  // <- change from SerialBlob


    //new field added payementMade
    private boolean paymentMade = false;
    private boolean paymentDone = false;

    @OneToOne(mappedBy = "employee")
//    @JsonManagedReference  // prevents circular serialization
    @JsonIgnore  // <-- Skip this field during JSON serialization

    private Payments payments;
}
