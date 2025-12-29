package com.htw.project.controller.impl;

import com.htw.project.controller.ContactMechController;
import com.htw.project.dto.ContactMechDto;
import com.htw.project.entities.ContactMech;
import com.htw.project.service.ContactMechService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;


@RestController
@Primary
@RequestMapping(path = "contacts")
public class ContactMechControllerImpl implements ContactMechController {

    private final ContactMechService contactMechService;

    @Autowired
    public ContactMechControllerImpl(ContactMechService contactMechService)
    {
        this.contactMechService= contactMechService;
    }

    @Override
    public ResponseEntity<ContactMechDto> add(ContactMechDto contactMechDto) {
        return new ResponseEntity<>(this.contactMechService.add(contactMechDto) , HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<ContactMechDto> findById(Long id) {
        return ResponseEntity.ok(this.contactMechService.findById(id));
    }

    @Override
    public ResponseEntity<List<ContactMechDto>> findAll() {
        return ResponseEntity.ok(this.contactMechService.findAll());
    }

    @Override
    public ResponseEntity<ContactMechDto> update(Long id, ContactMechDto contactMechDto) {
        return ResponseEntity.ok(this.contactMechService.update(id,contactMechDto));
    }

    @Override
    public void delete(Long id) {
        this.contactMechService.delete(id);
    }
}
