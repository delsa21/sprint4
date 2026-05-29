package com.graphql.demo.config;

import com.graphql.demo.model.Book;
import com.graphql.demo.model.Movie;
import com.graphql.demo.repository.BookRepository;
import com.graphql.demo.repository.MovieRepository;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner initDatabase(MovieRepository movieRepo, BookRepository bookRepo) {
        return args -> {

            List<Movie> movies = List.of(
                    Movie.builder().title("Inception").description(
                            "Un ladrón que roba secretos corporativos a través del uso de tecnología de compartir sueños.")
                            .director("Christopher Nolan").duration(148).genre("Ciencia Ficción").rating(8.8)
                            .category("MOVIE")
                            .imageUrl("https://via.placeholder.com/300x400/1a1a2e/e94560?text=INCEPTION").build(),
                    Movie.builder().title("The Dark Knight")
                            .description("Batman se enfrenta al Joker, un criminal que siembra el caos en Gotham City.")
                            .director("Christopher Nolan").duration(152).genre("Acción").rating(9.0).category("MOVIE")
                            .imageUrl("https://via.placeholder.com/300x400/16213e/0f3460?text=DARK+KNIGHT").build(),
                    Movie.builder().title("Interstellar")
                            .description(
                                    "Un equipo de exploradores viaja a través de un agujero de gusano en el espacio.")
                            .director("Christopher Nolan").duration(169).genre("Ciencia Ficción").rating(8.6)
                            .category("MOVIE")
                            .imageUrl("https://via.placeholder.com/300x400/0f3460/53354a?text=INTERSTELLAR").build(),
                    Movie.builder().title("Parasite")
                            .description("Una familia de clase baja se infiltra en la vida de una familia adinerada.")
                            .director("Bong Joon-ho").duration(132).genre("Drama").rating(8.5).category("MOVIE")
                            .imageUrl("https://via.placeholder.com/300x400/2c2c54/ff6b6b?text=PARASITE").build(),
                    Movie.builder().title("The Matrix").description(
                            "Un hacker descubre la verdad sobre su realidad y su papel en la guerra contra sus controladores.")
                            .director("Lana Wachowski").duration(136).genre("Ciencia Ficción").rating(8.7)
                            .category("MOVIE")
                            .imageUrl("https://via.placeholder.com/300x400/003300/00ff00?text=THE+MATRIX").build(),
                    Movie.builder().title("Avengers: Endgame")
                            .description(
                                    "Los Vengadores restantes buscan revertir los efectos del chasquido de Thanos.")
                            .director("Anthony Russo").duration(181).genre("Acción").rating(8.4).category("MOVIE")
                            .imageUrl("https://via.placeholder.com/300x400/1a0a2e/8b4fff?text=ENDGAME").build(),
                    Movie.builder().title("Joker")
                            .description("La historia de origen del villano más icónico de DC Comics.")
                            .director("Todd Phillips").duration(122).genre("Drama").rating(8.4).category("MOVIE")
                            .imageUrl("https://via.placeholder.com/300x400/2d0000/ff4500?text=JOKER").build(),
                    Movie.builder().title("Dune").description(
                            "El hijo de una familia noble interestelar acepta el viaje al planeta más peligroso del universo.")
                            .director("Denis Villeneuve").duration(155).genre("Ciencia Ficción").rating(8.0)
                            .category("MOVIE").imageUrl("https://via.placeholder.com/300x400/4a3000/ffd700?text=DUNE")
                            .build());
            movieRepo.saveAll(movies);

            List<Book> books = List.of(
                    Book.builder().title("El Señor de los Anillos")
                            .description("La historia épica de la búsqueda para destruir el Único Anillo.")
                            .author("J.R.R. Tolkien").pages(1178).genre("Fantasía").rating(9.0)
                            .isbn("978-0-618-64015-7").category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/1a2a1a/4a8c4a?text=LOTR").build(),
                    Book.builder().title("1984").description(
                            "Una distopía que describe una sociedad totalitaria bajo el régimen del Gran Hermano.")
                            .author("George Orwell").pages(328).genre("Ciencia Ficción").rating(8.8)
                            .isbn("978-0-452-28423-4").category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/1a0000/cc0000?text=1984").build(),
                    Book.builder().title("Dune")
                            .description(
                                    "La historia de Paul Atreides en el planeta desértico Arrakis, rico en especias.")
                            .author("Frank Herbert").pages(688).genre("Ciencia Ficción").rating(8.7)
                            .isbn("978-0-441-17271-9").category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/3d2b00/e6a817?text=DUNE+LIBRO").build(),
                    Book.builder().title("Harry Potter y la Piedra Filosofal")
                            .description("Un niño descubre que es un mago y asiste a la escuela Hogwarts.")
                            .author("J.K. Rowling").pages(309).genre("Fantasía").rating(8.5).isbn("978-0-439-70818-8")
                            .category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/1a0033/9400d3?text=HARRY+POTTER").build(),
                    Book.builder().title("El Alquimista")
                            .description("Un joven pastor viaja desde España a Egipto en busca de un tesoro enterrado.")
                            .author("Paulo Coelho").pages(208).genre("Ficción").rating(7.9).isbn("978-0-06-112241-5")
                            .category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/2a1a00/ff8c00?text=ALQUIMISTA").build(),
                    Book.builder().title("Sapiens")
                            .description(
                                    "Una breve historia de la humanidad desde el Homo Sapiens hasta la era moderna.")
                            .author("Yuval Noah Harari").pages(443).genre("No Ficción").rating(8.6)
                            .isbn("978-0-06-231609-7").category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/001a33/007acc?text=SAPIENS").build(),
                    Book.builder().title("El Nombre del Viento")
                            .description(
                                    "La historia de Kvothe, un mago legendario que relata su pasado a un cronista.")
                            .author("Patrick Rothfuss").pages(662).genre("Fantasía").rating(8.9)
                            .isbn("978-0-7564-0407-9").category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/0d0d1a/4169e1?text=NOMBRE+VIENTO").build(),
                    Book.builder().title("Fundación").description(
                            "La historia de Hari Seldon, quien usa la psicohistoria para preservar la civilización galáctica.")
                            .author("Isaac Asimov").pages(255).genre("Ciencia Ficción").rating(8.7)
                            .isbn("978-0-553-29335-7").category("BOOK")
                            .imageUrl("https://via.placeholder.com/300x400/000033/00bfff?text=FUNDACION").build());
            bookRepo.saveAll(books);

            System.out.println(
                    "✅ Base de datos inicializada con " + movies.size() + " películas y " + books.size() + " libros.");
        };
    }
}
