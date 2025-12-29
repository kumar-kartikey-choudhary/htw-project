package com.htw.project.service;

import com.htw.project.dto.ContactMechDto;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ContactMechService {
   ContactMechDto add(ContactMechDto contactMechDto);

   ContactMechDto findById(Long id) ;

    List<ContactMechDto> findAll() ;

    ContactMechDto update(Long id, ContactMechDto contactMechDto);

    void delete(Long id);
}
