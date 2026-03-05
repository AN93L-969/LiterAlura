package com.angel.LiterAlura.models;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String titulo;
    @ManyToMany(fetch =  FetchType.EAGER)
    @JoinTable(name = "libro_autor",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id"))
    private List<Autor> autores = new ArrayList<>();
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "libro_idiomas", joinColumns = @JoinColumn(name = "libro_id"))
    @Column(name = "idioma")
    private List<String> idioma = new ArrayList<>();
    private Integer totalDeDescargas;

    public Libro() {
    }

    public Libro(DatosLibro datosLibro) {
        this.titulo = datosLibro.titulo();
        this.idioma = new ArrayList<>(datosLibro.idiomas());
        this.totalDeDescargas = datosLibro.totalDeDescargas();
    }


//    public Libro(RespuestaAPI datosLibro) {
//        this.titulo = datosLibro.resultados().get(0).titulo();
//        this.idioma = datosLibro.resultados().get(0).idiomas();
//        this.totalDeDescargas = datosLibro.resultados().get(0).totalDeDescargas();
//    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }

    public List<String> getIdioma() {
        return idioma;
    }

    public void setIdioma(List<String> idioma) {
        this.idioma = idioma;
    }

    public Integer getTotalDeDescargas() {
        return totalDeDescargas;
    }

    public void setTotalDeDescargas(Integer totalDeDescargas) {
        this.totalDeDescargas = totalDeDescargas;
    }

    @Override
    public String toString() {
        return " -----------------------LIBRO-----------------------\n" +
                "| Titulo: " + titulo + '\n' +
                "| Autores: " + autores.stream()
                                            .map(Autor::getNombre)
                                            .collect(Collectors.joining(", ")) + '\n' +
                "| Idiomas: " + idioma.get(0) + '\n' +
                "| Total de descargas: " + totalDeDescargas + '\n' +
                " ---------------------------------------------------\n";
    }
}
