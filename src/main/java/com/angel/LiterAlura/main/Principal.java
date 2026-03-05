package com.angel.LiterAlura.main;

import com.angel.LiterAlura.models.*;
import com.angel.LiterAlura.repository.AutorRepository;
import com.angel.LiterAlura.repository.LibroRepository;
import com.angel.LiterAlura.service.ConsultaAPI;
import com.angel.LiterAlura.service.ConvierteDatos;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Principal {
private Scanner teclado = new Scanner(System.in);
    private ConsultaAPI consultaAPI = new ConsultaAPI(); //Instancia de la clase ConsultaAPI
    private final String URL_BASE = "https://gutendex.com/books/?"; //Constate que guarda como valor la url de la API
    private ConvierteDatos conversor = new ConvierteDatos(); //Instancia de la clase ConvierteDatos
    private LibroRepository libroRepositorio; //Instancia de la interfaz LibroRepository para poder utilizar JPA
    private AutorRepository autorRepositorio;
    private List<Libro> libros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();

    public Principal(LibroRepository libroRepositorio, AutorRepository autorRepositorio) {
        this.libroRepositorio = libroRepositorio;
        this.autorRepositorio = autorRepositorio;
    }

    public void muestraElMenu() {
        var opcion = -1;
        while (opcion != 0) {
            var menu = """
                    -----------------------------------------
                    Elija la opción a través de su número:\n
                    1 - Buscar libro por título
                    2 - Listar libros registrados
                    3 - Listar autores registrados
                    4 - Listar autores vivos en un determinado año
                    5 - Listar libros por idioma
                    
                    0 - Salir
                    """;
            System.out.println(menu);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion) {
                case 1:
                    buscarLibroPorTitulo();
                    break;
                case 2:
                    listarLibrosRegistrados();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosEnUnaDeterminadaFecha();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opción inválida");
            }
        }

    }

    //Este metodo se encargara de listar libros segun el idioma que ingrese el usuario:
    private void listarLibrosPorIdioma() {
        System.out.println("""
                \nIngrese el idioma de los librros que desea buscar, ejemplo:\n
                -> en = Ingles
                -> fr = Francés
                -> de = Alemán
                -> es = Español
                -> it = Italiano               
                \nIngrese unicamente la abreviatura del ifioma.
                """);

        var idioma = teclado.nextLine();

        if (!idioma.equals("en") && !idioma.equals("fr") && !idioma.equals("es") && !idioma.equals("it") && !idioma.equals("de") && !idioma.equals("hu")) {
            System.out.println("Porfavor ingrese un idioma valido!!!");
            return;
        }

        libros = libroRepositorio.buscarLibrosConEsteIdioma(idioma);

        libros.stream()
                .forEach(System.out::println);

    }

    //Metodo encargado de buscar a travez de la API un autor registrado en la base de datos que este vivo en una determinada fecha
    private void listarAutoresVivosEnUnaDeterminadaFecha() {
        System.out.println("\nIngrese el año en el que desea buscar autores vivos:");
        var anio = teclado.nextInt();

        if (anio <= 0) {
            System.out.println("Ingrese un año valido!!!");
            return;
        }

        autores = autorRepositorio.buscarAutorVivoEnEstaFecha(anio);

        autores.stream()
                .forEach(System.out::println);
    }

    private void listarAutoresRegistrados() {
        autores = autorRepositorio.buscarTodoConLibros();

        autores.stream()
                .forEach(System.out::println);
    }

    private void listarLibrosRegistrados() {
        libros = libroRepositorio.buscarTodoConAutores();

        libros.stream()
                .forEach(System.out::println);
    }

    //Método para buscar un libro mediante un fragmento del título
    private void buscarLibroPorTitulo() {
        System.out.println("\nIngrese el nombre del libro que desea buscar:");

        var fragmentoDeTitulo = teclado.nextLine(); //Le agregamos el fragmento De Título que ingreso el usuario a la variable
        var json = consultaAPI.obtenerDatos(URL_BASE +  "languages=es,en&search=" + fragmentoDeTitulo.replace(" ", "+"));
        RespuestaAPI respuesta = conversor.obtenerDatos(json, RespuestaAPI.class);

        //Objeto del tipo Optional para buscar en la API si el título buscado está presente o no en ella
        Optional<DatosLibro> libroBuscado = respuesta.resultados().stream()
                .filter(e -> e.titulo().toUpperCase()
                        .contains(fragmentoDeTitulo.toUpperCase()))
                .findFirst();

        //Bloque if para mostrar al usuario el resultado de su búsqueda
        if (libroBuscado.isPresent()) {
            System.out.println("Libro encontrado!!");

            String libro = libroBuscado.get().toString();

            System.out.println(libro);

            Libro libroAGuardar = new Libro(libroBuscado.get());
            Autor autorAGuardar =new Autor(respuesta);
            libroAGuardar.getAutores().add(autorAGuardar);
            autorAGuardar.getLibros().add(libroAGuardar);
            autorRepositorio.save(autorAGuardar);
            libroRepositorio.save(libroAGuardar);
        }else {
            System.out.println("Libro mo encontrado!!");
        }
    }
}
