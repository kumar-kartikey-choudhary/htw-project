package com.htw.project.entities;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "contact_mech")
public class ContactMech {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CONTACT_MECH_ID")
    private Long contactMechId;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    @Column(name = "CONTACT_MECH_CUSTOMER")
    private Customer customer;

    @Column(name = "CONTACT_STREET_ADDRESS", columnDefinition = "VARCHAR(50) NOT NULL", nullable = false)
    private String streetAddress;

    @Column(name = "CONTACT_MECH_CITY", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String city;

    @Column(name = "CONTACT_MECH_STATE", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String state;

    @Column(name = "CONTACT_MECH_POSTAL_CODE", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String postalCode;

    @Column(name = "CONTACT_MECH_PHONE_NUMBER", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String phoneNumber;

    @Column(name = "CONTACT_MECH_EMAIL", columnDefinition = "VARCHAR(20) NOT NULL", nullable = false)
    private String email;
}

