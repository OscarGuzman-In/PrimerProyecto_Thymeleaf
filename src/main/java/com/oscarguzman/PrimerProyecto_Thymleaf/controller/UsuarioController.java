package com.oscarguzman.PrimerProyecto_Thymleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Arrays;
import java.util.List;

@Controller
public class UsuarioController {

    @GetMapping("/usuario")
    public String mostrarUsuario(Model model) {

        model.addAttribute("Nombre", "Oscar Guzmán");
        model.addAttribute("Edad", 17);

        List<String> lista = Arrays.asList("Java", "MySQL", "SpringBoot", "HTML", "CSS", "JS");
        model.addAttribute("Habilidades", lista);

        return "usuario";
    }
}
