package com.example.bibliotecaduoc.Repository;

import org.springframework.stereotype.Repository;

import com.example.bibliotecaduoc.Model.libro;

import java.util.List;
import java.util.ArrayList;
@Repository
public class LibroRepository {
    //arreglo que guardara los libros
    private List<libro> listaLibros = new ArrayList<>();
    //metodo que retorne todos los libros
    public List<libro> obtenerLibros(){
        return listaLibros;
    }

    //metodo que busca libro por id
    public libro buscarLibroPorId(int id){
        for(libro libro : listaLibros){
            if(libro.getId() == id) {
                return libro;
            }
        }
        return null;

    }
    // buscar libro por isdn
    public libro buscarLibroPorIsdn(String isdn){
        for(libro libro : listaLibros){
            if(libro.getIsdn().equals(isdn)) {
                return libro;
            }
        }
        return null;

    }
    //metodo que guarda el libro en el arreglo
    public libro guardarLibro(libro lib){
        listaLibros.add(lib);
        return lib;
    }
    //metodo que actualiza el libro por el id
    public libro actualizarLibro(libro lib) {
        int id = 0;
        int idPosicion = 0;

        for (int i = 0; i < listaLibros.size(); i++) {
            if (listaLibros.get(i).getId() == lib.getId()) {
                id = lib.getId();
                idPosicion = i;
            }
        }

        libro libro1 = new libro();
        libro1.setId(id);
        libro1.setTitulo(lib.getTitulo());
        libro1.setIsdn(lib.getIsdn());
        libro1.setEditorial(lib.getEditorial());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());

        listaLibros.set(idPosicion, libro1);
        return libro1;
    }
    //metodo que elimina el libro por el id
    public void eliminarLibro(int id) {
    //alt 1
    libro lib = buscarLibroPorId(id);
    if (lib != null) {
        listaLibros.remove(lib);
    }
    //alt 2
    int idPosicion = 0;
    for (int i = 0; i < listaLibros.size(); i++) {
        if (listaLibros.get(i).getId() == id) {
            idPosicion = i;
            break;
        }
    }
    if (idPosicion > 0) {
        listaLibros.remove(idPosicion);
    }
    //alt 3
    listaLibros.removeIf(x -> x.getId() == id);
}
}