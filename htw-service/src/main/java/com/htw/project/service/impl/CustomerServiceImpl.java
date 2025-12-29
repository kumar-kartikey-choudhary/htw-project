package com.htw.project.service.impl;

import com.htw.project.dto.CustomerDto;
import com.htw.project.entities.Customer;
import com.htw.project.repository.CustomerRepository;
import com.htw.project.service.CustomerService;
import com.htw.project.utility.MapperUtility;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;


    @Autowired
    public CustomerServiceImpl(CustomerRepository repository)
    {
        this.repository = repository;
    }



    @Override
    public CustomerDto add(CustomerDto customerDto) {
        log.info("Inside @class CustomerServiceImpl @method add");
        if(customerDto.getCustomerId() != null)
        {
            this.update(customerDto.getCustomerId(), customerDto);
        }
        Customer customer = MapperUtility.convert(customerDto, Customer.class);
        customer = this.repository.saveAndFlush(customer);
        return MapperUtility.convert(customer , CustomerDto.class);
    }

    @Override
    public  CustomerDto findById(Long id) {
        log.info("Inside @class CustomerServiceImpl @method findById");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        Customer customer = this.repository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        return MapperUtility.convert(customer,CustomerDto.class);
    }

    @Override
    public List<CustomerDto> findAll() {
        log.info("Inside @class CustomerServiceImpl @method findAll");
         List<Customer> all = this.repository.findAll();
        return all.stream().map( customer -> {
           return MapperUtility.convert(customer, CustomerDto.class);
        }).toList();
    }

    @Override
    public CustomerDto update(Long id, CustomerDto customerDto) {
        log.info("Inside @class CustomerServiceImpl @method update");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        Customer customer = this.repository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        if(customer == null)
        {
            log.info("Customer is not found");
        }
        customer.setFirstName(customerDto.getFirstName());
        customer.setLastName(customerDto.getLastName());
        customer = this.repository.saveAndFlush(customer);
        return MapperUtility.convert(customer,CustomerDto.class);
    }

    @Override
    public void delete(Long id) {
        log.info("Inside @class CustomerServiceImpl @method delete");
        if(id == null)
        {
            throw new IllegalCallerException("Id cant be null");
        }
        Customer customer = this.repository.findById(id).orElseThrow(() -> new RuntimeException("Can not find customer by id"));
        this.repository.delete(customer);
        log.info("Deleted Successfully");
    }
}
