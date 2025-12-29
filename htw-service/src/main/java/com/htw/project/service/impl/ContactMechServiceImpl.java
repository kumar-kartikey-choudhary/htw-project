package com.htw.project.service.impl;

import com.htw.project.dto.ContactMechDto;
import com.htw.project.entities.ContactMech;
import com.htw.project.entities.Customer;
import com.htw.project.repository.ContactMechRepository;
import com.htw.project.repository.CustomerRepository;
import com.htw.project.service.ContactMechService;
import com.htw.project.utility.MapperUtility;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@Slf4j
public class ContactMechServiceImpl implements ContactMechService {

    private final ContactMechRepository contactMechRepository;
    private final CustomerRepository customerRepository;

    @Autowired
    public ContactMechServiceImpl(ContactMechRepository contactMechRepository,
                                  CustomerRepository customerRepository)
    {
        this.contactMechRepository = contactMechRepository;
        this.customerRepository = customerRepository;
    }

    @Override
    public ContactMechDto add(ContactMechDto contactMechDto) {
        log.info("Inside @class ContactMechServiceImpl @method add");
        if(contactMechDto.getContactMechId() != null)
        {
            this.update(contactMechDto.getContactMechId(), contactMechDto);
        }
        Customer customer = this.customerRepository.findById(contactMechDto.getCustomer().getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));
        ContactMech contactMech = MapperUtility.convert(contactMechDto, ContactMech.class);
        contactMech.setCustomer(customer);
        contactMech = this.contactMechRepository.saveAndFlush(contactMech);
        return MapperUtility.convert(contactMech , ContactMechDto.class);
    }

    @Override
    public ContactMechDto findById(Long id) {
        log.info("Inside @class ContactMechServiceImpl @method findById");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        ContactMech contactMech = this.contactMechRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        return MapperUtility.convert(contactMech,ContactMechDto.class);
    }

    @Override
    public List<ContactMechDto> findAll() {
        log.info("Inside @class ContactMechServiceImpl @method findAll");
        List<ContactMech> all = this.contactMechRepository.findAll();
        return all.stream().map( contactMech -> {
            return MapperUtility.convert(contactMech, ContactMechDto.class);
        }).toList();
    }

    @Override
    public ContactMechDto update(Long id, ContactMechDto contactMechDto) {
        log.info("Inside @class ContactMechServiceImpl @method update");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        ContactMech contactMech = this.contactMechRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        Customer customer = this.customerRepository.findById(contactMechDto.getCustomer().getCustomerId()).orElseThrow(() -> new RuntimeException("Customer not found"));
        contactMech.setCustomer(customer);
        contactMech.setCity(contactMechDto.getCity());
        contactMech.setEmail(contactMechDto.getEmail());
        contactMech.setPhoneNumber(contactMechDto.getPhoneNumber());
        contactMech = this.contactMechRepository.saveAndFlush(contactMech);
        return MapperUtility.convert(contactMech, ContactMechDto.class);
    }

    @Override
    public void delete(Long id) {
        log.info("Inside @class ContactMechServiceImpl @method delete");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        ContactMech contactMech = this.contactMechRepository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        this.contactMechRepository.delete(contactMech);
    }
}
