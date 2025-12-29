package com.htw.project.utility;

import org.springframework.beans.BeanUtils;

public class MapperUtility {
    public static <D, E> E convert(D dto, Class<E> entityClass) {
        try {
            E entity = entityClass.getDeclaredConstructor().newInstance();
            BeanUtils.copyProperties(dto, entity);
            return entity;
        } catch (Exception e) {
            throw new RuntimeException("Error while converting DTO to Entity", e);
        }
    }
}
