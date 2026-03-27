package com.example.bibliotecaduoc.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.bibliotecaduoc.Model.libro;
import com.example.bibliotecaduoc.Service.LibroServicee;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;



@Service
@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    @Autowired
    private LibroServicee libroService;

    @GetMapping
    public List<libro> listarLibros() {
        return libroService.getAllLibros();
    }
    @PostMapping
    public libro agregarLibro(@RequestBody libro libro) {
        return libroService.saveLibro(libro);
    }

    @GetMapping("{id}")
    public libro buscaLibro(@PathVariable int id) {
        return libroService.getLibroById(id);
    }

    @PutMapping("{id}")
    public libro actualizarLibro(@PathVariable int id, @RequestBody libro libro) {
        //el id lo usaremos más adelante
        return libroService.updateLibro(libro);
    }
    
    @DeleteMapping("{id}")
    public String eliminarLibro(@PathVariable int id) {
        return libroService.deleteLibro(id);
    }
    
    
}
