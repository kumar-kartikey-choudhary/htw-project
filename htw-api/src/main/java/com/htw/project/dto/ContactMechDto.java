package com.htw.project.dto;

import com.htw.project.entities.Customer;
import lombok.Data;

@Data
public class ContactMechDto {

    private Long contactMechId;
    private Customer customer;
    private String streetAddress;
    private String city;
    private String state;
    private String postalCode;
    private String phoneNumber;
    private String email;
}

