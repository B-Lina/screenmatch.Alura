package com.aluracursos.screenmatch;

import com.aluracursos.screenmatch.model.DatosEpisodio;
import com.aluracursos.screenmatch.model.DatosSerie;
import com.aluracursos.screenmatch.model.DatosTemporadas;
import com.aluracursos.screenmatch.principal.Principal;
import com.aluracursos.screenmatch.service.ConsumoAPI;
import com.aluracursos.screenmatch.service.ConvierteDatos;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class ScreenmatchApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ScreenmatchApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        //System.out.println("Hola mundo");
//        var consumoAPI = new ConsumoAPI();
//        var json = consumoAPI.obtenerDatos("https://www.omdbapi.com/?t=breaking+bad&apikey=5f3a4bc4");
//        System.out.println("La serie es : " + json);
//        ConvierteDatos conversor = new ConvierteDatos();
//        var dato = conversor.obtenerDatos(json, DatosSerie.class);
//        System.out.println(dato);
//        json = consumoAPI.obtenerDatos("https://www.omdbapi.com/?t=breaking+bad&Season=1&episode=1&apikey=5f3a4bc4");
//        var datosSeries = conversor.obtenerDatos(json, DatosEpisodio.class);
//        System.out.println("Datos Series:  \n" + datosSeries);

        Principal menuPrincipal = new Principal();
        menuPrincipal.muestraElMenu();



    }
}
