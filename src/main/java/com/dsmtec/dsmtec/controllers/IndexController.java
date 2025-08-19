package com.dsmtec.dsmtec.controllers;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.dsmtec.dsmtec.models.Componente;
import com.dsmtec.dsmtec.service.ComponenteService;

@Controller
public class IndexController {

    private final ComponenteService componenteService;

    // Injeção de dependência via construtor
    public IndexController(ComponenteService componenteService) {
        this.componenteService = componenteService;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<Componente> componentes = componenteService.listarTodos();
        model.addAttribute("componentes", componentes);
        return "index"; // Retorna o template index.html
    }

}
