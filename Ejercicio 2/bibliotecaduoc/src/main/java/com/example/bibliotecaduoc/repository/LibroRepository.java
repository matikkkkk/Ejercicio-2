package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Libro;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;  

@Repository
public class LibroRepository {
    private List<Libro> listaLibros = new ArrayList<>();


    public LibroRepository() {
        listaLibros.add(new Libro(1, "9789569646638", "Fuego y Sangre", "Penguin Random House Grupo Editorial", 2018, "George R. R. Martin"));
        listaLibros.add(new Libro(2, "9789563494150", "Quique Hache: El Mall Embrujado y Otras Historias", "Sm Ediciones", 2014, "Sergio Gomez"));
        listaLibros.add(new Libro(3, "9781484256251", "Spring Boot Persistence Best Practices", "Apress", 2020, "Anghel Leonard"));
        listaLibros.add(new Libro(4, "9789566075752", "Harry Potter y la piedra filosofal", "Salamandra", 2024, "J. K. Rowling"));
        listaLibros.add(new Libro(5, "9780439139601", "Harry Potter y el prisionero de Azkaban", "Scholastic", 1999, "J. K. Rowling"));
        listaLibros.add(new Libro(6, "9780439136365", "Harry Potter y el cáliz de fuego", "Scholastic", 2000, "J. K. Rowling"));
        listaLibros.add(new Libro(7, "9780321127426", "Effective Java", "AddisonWesley", 2008, "Joshua Bloch"));
        listaLibros.add(new Libro(8, "9780134685991", "Clean Architecture", "Prentice Hall", 2017, "Robert C. Martin"));
        listaLibros.add(new Libro(9, "9780201633610", "Design Patterns", "AddisonWesley", 1994, "Erich Gamma, Richard Helm, Ralph Johnson, John Vlissides"));
        listaLibros.add(new Libro(10, "9780132350884", "Clean Code", "Prentice Hall", 2008, "Robert C. Martin"));
        listaLibros.add(new Libro(11, "9781491950357", "Learning Spring Boot 2.0", "O'Reilly Media", 2018, "Greg L. Turnquist"));
        listaLibros.add(new Libro(12, "9781617292545", "Spring  Microservices in Action", "Manning Publications", 2017, "John Carnell"));
        listaLibros.add(new Libro(13, "9781786463784", "Spring Boot 2.0 Projects", "Packt Publishing", 2018, "Mohamed Sanaulla"));
        listaLibros.add(new Libro(14, "9781787125999", "Spring Boot 2.0 Cookbook", "Packt Publishing", 2018, "Alex Antonov"));
        listaLibros.add(new Libro(15, "9781787125999", "Spring Boot 2.0 Cookbook", "Packt Publishing", 2018, "Alex Antonov"));
    }

    public List<Libro> obteneLibros() {
        return listaLibros;
    }

    public Libro buscarPorId(int id) {
        // Para cada Libro (que llamaremos libro) que encuentres dentro de la lista listaLibros, haz lo siguiente...
        for (Libro libro : listaLibros) {
            if (libro.getId() == id) {
                return libro;
            }
        }
        return null;    
    }

    // Buscar un libro por su isbn
    public Libro buscarPorIsbn(String isbn) {
        for (Libro libro : listaLibros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;    
    }

    public List<Libro> buscarPorAnio(int anio) {
    // 1. Creamos una lista vacía para guardar los resultados 
        List<Libro> librosEncontrados = new ArrayList<>();

        // 2. Recorremos la lista completa
        for (Libro libro : listaLibros) {
            // 3. Si el año coincide, lo agregamos a nuestra "canasta"
            if (libro.getFechaPublicacion() == anio) {
                librosEncontrados.add(libro);
            }
        }

        // 4. Devolvemos la lista (puede estar llena o vacía si no hubo coincidencias)
        return librosEncontrados; 
    }



        public List<Libro> buscarPorAutor(String autor) {
    // 1. Creamos una lista vacía para guardar los resultados 
        List<Libro> librosEncontrados = new ArrayList<>();

        // 2. Recorremos la lista completa
        for (Libro libro : listaLibros) {
            // 3. Si el año coincide, lo agregamos a nuestra "canasta"
            if (libro.getAutor().equals(autor)) {
                librosEncontrados.add(libro);
            }
        }

        // 4. Devolvemos la lista (puede estar llena o vacía si no hubo coincidencias)
        return librosEncontrados; 
    }




    public Libro buscarAllPorAnio(int anio) {
        for (Libro libro : listaLibros) {
            if (libro.getFechaPublicacion() == anio) {
                return libro;
            }
        }
        return null;    
    }

    public Libro guardar(Libro lib) {
        listaLibros.add(lib);
        return lib;
    }

    public Libro actualizar(Libro lib) {
        int id = 0;
        int idPosicion = 0;

        for (int i = 0; i < listaLibros.size(); i++) {
            if (listaLibros.get(i).getId() == lib.getId()) {
                id = lib.getId();
                idPosicion = i;
            }
        }
        Libro libro1 = new Libro();
        libro1.setId(id);   
        libro1.setTitulo(lib.getTitulo());
        libro1.setAutor(lib.getAutor());
        libro1.setFechaPublicacion(lib.getFechaPublicacion());
        libro1.setEditorial(lib.getEditorial());
        libro1.setIsbn(lib.getIsbn());

        listaLibros.set(idPosicion, libro1);
        return libro1;
    }

    public void eliminar(int id) {
        /*
        // alternativa 1: eliminar por posición
        Libro libro = buscarPorId(id);
        if (libro != null) {
            listaLibros.remove(libro);
        }

        // alternativa 2: eliminar por id
        int idPosicion = 0;
        for (int i = 0; i < listaLibros.size(); i++) {
            if (listaLibros.get(i).getId() == id) {
                idPosicion = i;
                break;
            }
        }
        if (idPosicion >= 0) {
            listaLibros.remove(idPosicion);
        }   
            */

        // alternativa 3: eliminar por id usando removeIf
        listaLibros.removeIf(x -> x.getId() == id);
    }

    public int totalLibros() {
        return listaLibros.size();
    }

    // **************************************************************
    // BUSCAR EL LIBRO MÁS ANTIGUO (el de menor año)
    // **************************************************************
    public Libro buscarLibroMasAntiguo() {

        // 1. Si la lista está vacía, no hay nada que buscar
        if (listaLibros.isEmpty()) {
            return null;
        }

        // 2. Suponemos que el primer libro es el más antiguo
        Libro masAntiguo = listaLibros.get(0);

        // 3. Recorremos todos los libros
        // Creamos un ciclo que se repite por cada libro (que llamaremos libro) que encuentres dentro de la lista listaLibros, haz lo siguiente...
        for (Libro libro : listaLibros) {

            // 4. Comparamos por año de publicación
            if (libro.getFechaPublicacion() < masAntiguo.getFechaPublicacion()) {
                masAntiguo = libro; // encontramos uno más antiguo, lo guardamos
            }
        }

        // 5. Devolvemos el libro más antiguo encontrado
        return masAntiguo;
    }

    // **************************************************************
    // BUSCAR EL LIBRO MÁS NUEVO (el de mayor año)
    // **************************************************************
    public Libro buscarLibroMasNuevo() {

        if (listaLibros.isEmpty()) {
            return null;
        }

        // Suponemos que el primer libro es el más nuevo
        Libro masNuevo = listaLibros.get(0);

        // Recorremos todos los libros
        for (Libro libro : listaLibros) {

            // Si encontramos uno con año MAYOR, lo reemplazamos
            if (libro.getFechaPublicacion() > masNuevo.getFechaPublicacion()) {
                masNuevo = libro;
            }
        }

        return masNuevo;
    }

    // **************************************************************
    // LISTAR LIBROS ORDENADOS POR AÑO (del más antiguo al más nuevo)
    // **************************************************************
    public List<Libro> ordenarLibrosPorAnio() {

        // 1. Creamos una nueva lista para NO modificar la original
        List<Libro> listaOrdenada = new ArrayList<>(listaLibros);

        // 2. Usamos sort con una comparación sencilla por año
        listaOrdenada.sort((a, b) -> a.getFechaPublicacion() - b.getFechaPublicacion());

        // 3. Devolvemos la lista ordenada
        return listaOrdenada;
    }

    // Se devuelven como List<Libro> porque tu controlador así lo requiere.


}
