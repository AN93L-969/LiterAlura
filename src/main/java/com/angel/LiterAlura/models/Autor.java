package com.angel.LiterAlura.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer fechaDeNacimiento;
    private Integer fechaDeFallecimiento;
    @ManyToMany(mappedBy = "autores", fetch = FetchType.EAGER)
    private List<Libro> libros = new ArrayList<>();

    public Autor() {
    }

    public Autor(RespuestaAPI datosAutor) {
        this.nombre = datosAutor.resultados().get(0).autores().get(0).autor();
        this.fechaDeNacimiento = datosAutor.resultados().get(0).autores().get(0).fechaDeNacimiento();
        this.fechaDeFallecimiento = datosAutor.resultados().get(0).autores().get(0).fechaDeFallecimiento();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getFechaDeNacimiento() {
        return fechaDeNacimiento;
    }

    public void setFechaDeNacimiento(Integer fechaDeNacimiento) {
        this.fechaDeNacimiento = fechaDeNacimiento;
    }

    public Integer getFechaDeFallecimiento() {
        return fechaDeFallecimiento;
    }

    public void setFechaDeFallecimiento(Integer fechaDeFallecimiento) {
        this.fechaDeFallecimiento = fechaDeFallecimiento;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }

    @Override
    public String toString() {
        return " -----------------------AUTOR-----------------------\n" +
                "| Nombre: " + nombre + '\n' +
                "| Fecha de nacimiento: " + fechaDeNacimiento + '\n' +
                "| Fecha de fallecimiento: " + fechaDeFallecimiento + '\n' +
                "| Libros: " + libros.stream()
                                        .map(Libro::getTitulo)
                                        .collect(Collectors.joining(", "))+ '\n' +
                " ---------------------------------------------------\n";
    }
}
