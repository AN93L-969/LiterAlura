package com.angel.LiterAlura.repository;

import com.angel.LiterAlura.models.Autor;
import com.angel.LiterAlura.models.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor,Long> {

    @Query("SELECT a FROM Autor a JOIN FETCH a.libros")
    List<Autor> buscarTodoConLibros();

    @Query("SELECT a FROM Autor a WHERE a.fechaDeNacimiento <= :anio AND (a.fechaDeFallecimiento IS NULL OR a.fechaDeFallecimiento >= :anio)")
    List<Autor> buscarAutorVivoEnEstaFecha(Integer anio);
}
