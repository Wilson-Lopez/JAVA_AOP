// MainController.java
package com.Lopez.Grud_Spring_Boot.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MainController {

    @GetMapping("/")
    public String inicio() {
        return "inicio";
    }

    @GetMapping("/docente")
    public String docente() {
        return "docente";
    }
}
