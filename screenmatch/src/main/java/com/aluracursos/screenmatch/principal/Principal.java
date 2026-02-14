package com.aluracursos.screenmatch.principal;

import com.aluracursos.screenmatch.model.DatosEpisodio;
import com.aluracursos.screenmatch.model.DatosSerie;
import com.aluracursos.screenmatch.model.DatosTemporadas;
import com.aluracursos.screenmatch.model.Episodio;
import com.aluracursos.screenmatch.service.ConsumoAPI;
import com.aluracursos.screenmatch.service.ConvierteDatos;
import org.springframework.format.annotation.DateTimeFormat;
import org.w3c.dom.ls.LSOutput;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Principal {

    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoAPI = new ConsumoAPI();
    private ConvierteDatos conversor = new ConvierteDatos();

    private final String URL_BASE = "https://www.omdbapi.com/?t=";
    private final String API_KEY = "&apikey=5f3a4bc4";

    public void muestraElMenu(){
        System.out.println("Escribe el nombre de la serie a buscar");
        var nombreSerie = teclado.nextLine();
        var json = consumoAPI.obtenerDatos(URL_BASE + nombreSerie.replace(" ","+")+API_KEY);
        System.out.println(json);
        var datos = conversor.obtenerDatos(json, DatosSerie.class);
        System.out.println(datos);

        List<DatosTemporadas> temporadas = new ArrayList<>();
        for (int i = 1; i <= datos.totalTemporadas(); i++) {
            json = consumoAPI.obtenerDatos(URL_BASE + nombreSerie.replace(" ","+")+ "&Season=" +i+API_KEY);
            var datosTemporadas = conversor.obtenerDatos(json,DatosTemporadas.class);
            temporadas.add(datosTemporadas);
        }
        //temporadas.forEach(System.out::println);

        //temporadas.forEach(t -> t.episodios().forEach(e-> System.out.println(e.titulo())));

        // Convertir la lista al tipo DatosEpisodio
        System.out.println("Mejores Episodios");
        List<DatosEpisodio> datosEpisodios = temporadas.stream()
                .flatMap(t-> t.episodios().stream())
                .collect(Collectors.toList());

        //System.out.println("Cantidad de episodios a procesar: " + datosEpisodios.size());

//        // Ecribir el top 5 episodios de la serie
//        datosEpisodios.stream()
//                .filter( e -> !e.evaluacion().equalsIgnoreCase("N/A"))
//                //.peek(e-> System.out.println("Primer filtro (N/A" + e))
//                .sorted(Comparator.comparing(DatosEpisodio::evaluacion).reversed())
//                //.peek(e-> System.out.println("Segundo Filtro Ordenar (M>m)" + e))
//                .map(e->e.titulo().toUpperCase())
//                //.peek(e-> System.out.println("Tercer Filtro Matuscula (m>M)" + e))
//                .limit(5)
//                .forEach(System.out::println);

        // Covertiendo los datos a una lista del tipo episodios
        List<Episodio> episodios = temporadas.stream()
                .flatMap(t-> t.episodios().stream()
                        .map(d-> new Episodio(t.numeroTemporada(),d)))
                .collect(Collectors.toList());

       // episodios.forEach(System.out::println);

        // Busqueda de episodios por fecha - A partir de un año

//        System.out.println("Indica el año a partir del cual quieres ver os episodios ");
//        var fecha = teclado.nextInt();
//        teclado.nextLine();

//        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
//
//        LocalDate fechaBusqueda = LocalDate.of(fecha,1,1);
////
//        episodios.stream()
//                .filter(e -> e.getFechaDeLanzamiento() != null && e.getFechaDeLanzamiento().isAfter(fechaBusqueda))
//                .forEach( e -> System.out.println(
//                        "Temporada: " + e.getTemporada() +
//                                "Episodio: " + e.getTitulo()+
//                                "Fecha de lanzamiento: " + e.getFechaDeLanzamiento().format(dtf)
//                ));

        // Buscar espisodios por tituloe

//        System.out.println("Ingresa el titulo del episodio que deseea ver");
//        var pedazoTitulo = teclado.nextLine();
//        Optional<Episodio> episodioBuscado = episodios.stream()
//                .filter(e -> e.getTitulo().toUpperCase().contains(pedazoTitulo.toUpperCase()))
//                .findFirst();
//        if(episodioBuscado.isPresent()){
//            System.out.println("Episodio Encontrado");+
//            System.out.println("Los datos son : " + episodioBuscado.get());
//        }else
//            System.out.println("Episodio no encontrado");
//        }

        Map<Integer,Double> evaluacionPorTemporada = episodios.stream()
                .filter(e->e.getEvaluacion()>0.0)
                .collect(Collectors.groupingBy(Episodio::getTemporada,Collectors.averagingDouble(Episodio::getEvaluacion)));
        System.out.println(evaluacionPorTemporada);

        DoubleSummaryStatistics est = episodios.stream()
                .filter(e-> e.getEvaluacion()>0.0)
                .collect(Collectors.summarizingDouble(Episodio::getEvaluacion));
        System.out.println("Media de evaluaciones " + est.getAverage());
        System.out.println("Episodio Mejor Evaluado " + est.getMax());
        System.out.println("Episodio peor evaluado " + est.getMin());

    }


}
