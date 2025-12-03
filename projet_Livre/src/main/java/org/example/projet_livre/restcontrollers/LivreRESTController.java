package org.example.projet_livre.restcontrollers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.example.projet_livre.entities.Livre;
import org.example.projet_livre.service.LivreService;

@RestController
@RequestMapping("/livres")
@CrossOrigin(origins = "*")
public class LivreRESTController {
    
    @Autowired
    LivreService livreService;
    
    @GetMapping("/all")
    public List<Livre> getAllLivres() {
        return livreService.getAllLivres();
    }
    
    @GetMapping("/getbyid/{id}")
    public Livre getLivreById(@PathVariable("id") Long id) {
        return livreService.getLivre(id);
    }
    
    @PostMapping("/addlivre")
    public Livre createLivre(@RequestBody Livre livre) {
        return livreService.saveLivre(livre);
    }
    
    @PutMapping("/updatelivre")
    public Livre updateLivre(@RequestBody Livre livre) {
        return livreService.updateLivre(livre);
    }
    
    @DeleteMapping("/dellivre/{id}")
    public void deleteLivre(@PathVariable("id") Long id) {
        livreService.deleteLivreById(id);
    }
    
    @GetMapping("/livresaut/{idAut}")
    public List<Livre> getLivresByAutId(@PathVariable("idAut") Long idAut) {
        return livreService.findByAuteurIdAuteur(idAut);
    }
}