package com.example.bibliotecaduoc.controller;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.services.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping("/api/v1/libros")

public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public List<Libro> listarLibros() {
        return libroService.getLibros();
    }

    @PostMapping
    public Libro guardarLibro(@RequestBody Libro libro) {
        return libroService.saveLibro(libro);
    }
    // ****************************************************************
    @PostMapping("/todos")
    public List<Libro> guardarTodosLibros(@RequestBody List<Libro> libros) {
        return libroService.saveAllLibros(libros);
    }
    // ****************************************************************
    @GetMapping("/{id}")
    public Libro obtenerLibroPorId(@PathVariable int id) {
        return libroService.getLibroId(id);
    }

    @PutMapping("/{id}")
    public Libro actualizarLibro(@PathVariable int id, @RequestBody Libro libro) {
        libro.setId(id);
        return libroService.updateLibro(libro);
    }

    @DeleteMapping("/{id}")
    public String eliminarLibro(@PathVariable int id) {
        return libroService.deleteLibro(id);
    }

    @GetMapping("/total")
    public int totalLibrosV2() {
        return libroService.totalLibrosV2();
    }

    @GetMapping("/isbn/{isbn}")
    public Libro obtenerLibroPorIsbn(@PathVariable String isbn) {
        return libroService.getLibroIsbn(isbn);
    }

    @GetMapping("/fecha/{anio}")
    public List<Libro> obtenerLibrosPorAnio(@PathVariable int anio) {
        return libroService.getLibrosAnio(anio);
    }

    @GetMapping("/autor/{autor}")
    public List<Libro> obtenerLibrosPorAutor(@PathVariable String autor) {
        return libroService.getLibrosPorAutor(autor);
    }


  @GetMapping("/reportes/{buscar}")
    public List<Libro> obtenerLibrosPorFecha(@PathVariable String buscar) {
    // Usamos .equals() para comparar el contenido del texto
    if ("antiguo".equals(buscar)) {

        return libroService.getLibrosAntiguos();

    } else if ("nuevo".equals(buscar)) {
        return libroService.getLibrosNuevos();

    } else if ("ordenado".equals(buscar)) {
        return libroService.getLibrosOrdenados();
        
    } else {
        return new ArrayList<>(); // Retornar lista vacía si la opción no existe
    }
}

    

}






