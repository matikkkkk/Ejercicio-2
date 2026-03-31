package com.example.bibliotecaduoc.services;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.repository.LibroRepository;   
import org.springframework.beans.factory.annotation.Autowired;
// stereotype.Service es una anotación que indica que esta clase es un servicio en el contexto de Spring. 
// Esto permite que Spring la gestione como un componente y la inyecte donde sea necesario.
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros() {
        return libroRepository.obteneLibros();
    }   

    public Libro saveLibro(Libro libro) {
        return libroRepository.guardar(libro);
    }

    public Libro getLibroId(int id) {
        return libroRepository.buscarPorId(id);
    }

    public Libro getLibroIsbn(String isbn) {
        return libroRepository.buscarPorIsbn(isbn);
    }

    public List<Libro> getLibrosAnio(int anio) {
        return libroRepository.buscarPorAnio(anio);
    }

    public List<Libro> getLibrosPorAutor(String autor){
        return libroRepository.buscarPorAutor(autor);
    }

    public Libro updateLibro(Libro libro) {
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id) {
        libroRepository.eliminar(id);
        return "Libro eliminado correctamente";
    }

    // ****************************************************************
    // Método para guardar una lista de libros
    public List<Libro> saveAllLibros(List<Libro> nuevosLibros) {
        // Agregamos toda la colección recibida a nuestra lista principal
        // "Por cada Libro (que llamaremos libro) que encuentres dentro de la lista nuevosLibros, haz lo siguiente..."
        for (Libro libro : nuevosLibros) {
            libroRepository.guardar(libro);
        }
        return nuevosLibros;
    }
    // ****************************************************************

    public int totalLibrosV1() {
        return libroRepository.obteneLibros().size();
    }

    public int totalLibrosV2() {
        return libroRepository.totalLibros();
    }


    // **************************************************************
    // Obtener libro más antiguo
    // **************************************************************
    public List<Libro> getLibrosAntiguos() {
        Libro libro = libroRepository.buscarLibroMasAntiguo();

        // Lo metemos en una lista para que coincida con el formato del controller
        List<Libro> resultado = new ArrayList<>();
        if (libro != null) {
            resultado.add(libro);
        }
        return resultado;
    }

    // **************************************************************
    // Obtener libro más nuevo
    // **************************************************************
    public List<Libro> getLibrosNuevos() {
        Libro libro = libroRepository.buscarLibroMasNuevo();

        List<Libro> resultado = new ArrayList<>();
        if (libro != null) {
            resultado.add(libro);
        }
        return resultado;
    }

    // **************************************************************
    // Obtener libros ordenados por año
    // **************************************************************
    public List<Libro> getLibrosOrdenados() {
        return libroRepository.ordenarLibrosPorAnio();
    }
    
}
