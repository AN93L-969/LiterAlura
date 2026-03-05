package com.angel.LiterAlura.models;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;
import java.util.stream.Collectors;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DatosLibro (@JsonAlias("title") String titulo,
                          @JsonAlias("authors") List<DatosAutor> autores,
                          @JsonAlias("languages") List<String> idiomas,
                          @JsonAlias("download_count") Integer totalDeDescargas){
    @Override
    public String toString() {
        return " -----------------------LIBRO-----------------------\n" +
               "| Titulo: " + titulo + '\n' +
               "| Autores: " + autores.stream()
                                        .map(DatosAutor::autor)
                                        .collect(Collectors.joining(", "))+ '\n' +
               "| Idiomas: " + String.join(", ", idiomas)+ '\n' +
               "| Total de descargas: " + totalDeDescargas + '\n' +
               " ---------------------------------------------------\n";
    }
}
