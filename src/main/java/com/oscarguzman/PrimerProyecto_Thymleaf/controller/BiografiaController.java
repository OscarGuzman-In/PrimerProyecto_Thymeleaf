package com.oscarguzman.PrimerProyecto_Thymleaf.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class BiografiaController {

    @GetMapping("/biografia")
    public String mostrarBiografia (Model model){
        model.addAttribute("Biografia",
                "Vivo en San José Pinula, Guatemala, actualmente, estudio en la fundacion Kinal desde hace un año y medio, sigo la carrera de informatica. " +
                        "Me identifico como: Persona curiosa y perseverante que busca aprender, crecer y dejar una huella positiva en todo lo que hace." +
                        "Me gusta mi carrera, me es dificil entender a veces, hay dias que siento que es como el primer dia que llegue, no entendia nada,sin embargo, quiero seguir con mas." +
                        "Amo la musica, escucho todo tipo de musica pero ultimamente me esta gustando mucho el rock en español, mas el chapin. La cancion que mas escucho estos dias es -Peleando con Dios-" +
                        "Me gusta el futbol, toda actividad fisica en realidad, pero el futbol, es el lugar seguro." +
                        "Lo que mas amo y lo mas importante ahora y siempre, sera mi familia.");
        return "biografia";
    }

}
