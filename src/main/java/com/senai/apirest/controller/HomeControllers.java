package com.senai.apirest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HomeControllers {
@GetMapping ("/") // Rota raiz
    public String home(){
         return "<h2>Somativa Prof Daniel</h2>"
             + "<p>Computação em Nuvem - SENAI 2026</p>"
             + "<p>Desenvolvido por: Ryan Vinicius</p>"
             + "<p>API desenvolvida com Java e Spring Boot</p>"
                +"<p>Curso Tecnólogo em Análise e Desenvolvimento de Sistemas</p>"
                + "<p>UniSenai - 2026</p>";
        
    }   
 

    
} 
    

