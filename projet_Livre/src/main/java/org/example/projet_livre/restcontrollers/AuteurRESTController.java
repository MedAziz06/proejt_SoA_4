package org.example.projet_livre.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.example.projet_livre.entities.Auteur;
import org.example.projet_livre.repos.AuteurRepository;

@RestController
@RequestMapping("/auteurs")
@CrossOrigin(origins = "*")
public class AuteurRESTController {
    
    @Autowired
    AuteurRepository auteurRepository;
    
    @GetMapping("/all")
    public List<Auteur> getAllAuteurs() {
        return auteurRepository.findAll();
    }
    
    @GetMapping("/getbyid/{id}")
    public Auteur getAuteurById(@PathVariable("id") Long id) {
        return auteurRepository.findById(id).orElse(null);
    }
}