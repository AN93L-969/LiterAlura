package com.angel.LiterAlura;

import com.angel.LiterAlura.main.Principal;
import com.angel.LiterAlura.models.DatosLibro;
import com.angel.LiterAlura.models.RespuestaAPI;
import com.angel.LiterAlura.repository.AutorRepository;
import com.angel.LiterAlura.repository.LibroRepository;
import com.angel.LiterAlura.service.ConsultaAPI;
import com.angel.LiterAlura.service.ConvierteDatos;
import org.hibernate.annotations.UpdateTimestamp;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

	@Autowired
	private LibroRepository libroRepositorio;
	@Autowired
	private AutorRepository autorRepositorio;

	public static void main(String[] args) {
		SpringApplication.run(LiterAluraApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {

        Principal principal = new Principal(libroRepositorio, autorRepositorio);
        principal.muestraElMenu();

//		ConsultaAPI conexionAPI = new ConsultaAPI();
//        ConvierteDatos conversor = new ConvierteDatos();
//
//        var json = conexionAPI.obtenerDatos("https://gutendex.com/books/?search=The+Federalist+Papers");
//        RespuestaAPI respuesta = conversor.obtenerDatos(json, RespuestaAPI.class);
//        DatosLibro libro = respuesta.resultados().get(0);
//        String libroBuscado = libro.toString();
//        String titulo = libro.titulo();
//        String autor = libro.autores().get(0).autor();
//        Integer descargas = libro.totalDeDescargas();
//
//        System.out.println(json);
//        System.out.println(libroBuscado);
	}
}
