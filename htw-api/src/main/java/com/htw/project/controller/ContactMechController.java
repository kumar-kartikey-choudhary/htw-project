package com.htw.project.controller;

import com.htw.project.dto.ContactMechDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

public interface ContactMechController {
    @PostMapping()
    ResponseEntity<ContactMechDto> add(@RequestBody ContactMechDto contactMechDto);


    @GetMapping(path =  "{id}")
    ResponseEntity<ContactMechDto> findById(@PathVariable(name = "id") Long id);

    @GetMapping
    ResponseEntity<List<ContactMechDto>> findAll();

    @PutMapping(path = "{id}")
    ResponseEntity<ContactMechDto> update(@PathVariable(name = "id") Long id, @RequestBody ContactMechDto contactMechDto);


    @DeleteMapping(path = "{id}")
    void delete(@PathVariable(name = "id") Long id);

}
