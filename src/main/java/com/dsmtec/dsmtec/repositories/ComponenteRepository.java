package com.dsmtec.dsmtec.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dsmtec.dsmtec.models.Componente;

public interface ComponenteRepository extends JpaRepository<Componente, Long> {
    // Additional query methods can be defined here if needed

}
