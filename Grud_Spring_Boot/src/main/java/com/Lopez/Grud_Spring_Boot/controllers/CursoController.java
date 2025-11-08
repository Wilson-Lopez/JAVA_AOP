// CursoController.java
package com.Lopez.Grud_Spring_Boot.controllers;

import org.springframework.ui.Model;
import com.Lopez.Grud_Spring_Boot.services.CursoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes("curso")
public class CursoController {

    @Autowired
    private CursoService cursoService;

    @RequestMapping(value = "/listar", method = RequestMethod.GET)
    public String listarCurso(Model model) {
        model.addAttribute("cursos", cursoService.listar());
        return "listar";
    }
}
