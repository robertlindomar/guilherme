package com.dsmtec.dsmtec.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.dsmtec.dsmtec.models.Componente;
import com.dsmtec.dsmtec.repositories.ComponenteRepository;

@Service
public class ComponenteService {

    private final ComponenteRepository componenteRepository;

    public ComponenteService(ComponenteRepository componenteRepository) {
        this.componenteRepository = componenteRepository;
    }

    public List<Componente> listarTodos() {
        return componenteRepository.findAll();
    }

}
