package com.g0nzalo.curso.library.models;


import jakarta.persistence.*;
import lombok.Data;

// Le dice a JPA: "Esta clase es una entidad que se va a mapear a una tabla en la BD"
// Sin esto, Spring no sabe que debe crear una tabla
@Entity

// Define el nombre de la tabla en MySQL
// Si no lo pones, usa el nombre de la clase (sería book)
@Table(name = "books")

// Genera automáticamente: getters, setters, toString(), equals(), hashCode()
// De lo contrario lo haria manual
@Data

public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String autor;
    private String isbn;

    @Column(name = "available")
    private boolean available = true;


// Esto es lo que haria la clase en MySql
//
//    CREATE TABLE books (
//            id BIGINT AUTO_INCREMENT PRIMARY KEY,
//            title VARCHAR(255),
//            author VARCHAR(255),
//            isbn VARCHAR(255),
//            available BOOLEAN
//            );


   }
