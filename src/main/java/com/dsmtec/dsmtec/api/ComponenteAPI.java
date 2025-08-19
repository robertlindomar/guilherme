package com.dsmtec.dsmtec.api;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dsmtec.dsmtec.models.Componente;
import com.dsmtec.dsmtec.service.ComponenteService;

@RestController
@RequestMapping("/api/componentes")
public class ComponenteAPI {

    private final ComponenteService componenteService;

    public ComponenteAPI(ComponenteService componenteService) {
        this.componenteService = componenteService;
    }

    @GetMapping
    public ResponseEntity<List<Componente>> listarTodos() {
        return ResponseEntity.ok(componenteService.listarTodos());
    }

}
