package com.example.bibliotecaduoc.Service;
import com.example.bibliotecaduoc.Model.libro;
import com.example.bibliotecaduoc.Repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service

public class LibroServicee {
    @Autowired
    private LibroRepository libroRepository;
    public List<libro> getAllLibros() {
        return libroRepository.obtenerLibros();
    }
    public libro saveLibro(libro lib) {
        return libroRepository.guardarLibro(lib);
    }
    public libro getLibroById(int id) {
        return libroRepository.buscarLibroPorId(id);
    }
    public libro updateLibro(libro lib) {
        return libroRepository.actualizarLibro(lib);
    }
    public String deleteLibro(int id) {
        libroRepository.eliminarLibro(id);
        return "Libro eliminado correctamente";
    }
}
