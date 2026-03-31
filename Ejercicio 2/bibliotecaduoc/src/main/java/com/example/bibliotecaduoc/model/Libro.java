package com.example.bibliotecaduoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Lombok es una biblioteca que reduce el código repetitivo en Java, como getters, setters, constructores, etc.
// @Data genera automáticamente getters, setters, toString, equals y hashCode para todos los campos de la clase.
@Data
// @AllArgsConstructor genera un constructor con un parámetro para cada campo de la clase.
@AllArgsConstructor
// @NoArgsConstructor genera un constructor sin parámetros.
@NoArgsConstructor

public class Libro {
    private int id;
    private String isbn;
    private String titulo;
    private String editorial;
    private int fechaPublicacion;
    private String autor;
}

