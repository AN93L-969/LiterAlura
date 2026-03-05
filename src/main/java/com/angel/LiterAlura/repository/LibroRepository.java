package com.angel.LiterAlura.repository;

import com.angel.LiterAlura.models.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    @Query("SELECT l FROM Libro l JOIN FETCH l.autores")
    List<Libro> buscarTodoConAutores();

    @Query("SELECT l FROM Libro l WHERE :idioma MEMBER OF l.idioma")
    List<Libro> buscarLibrosConEsteIdioma(String idioma);
}
