package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.application.service.EstudianteService;
import ec.edu.uce.domain.model.Estudiante;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private EstudianteService estudianteService;

        @Override
        public int run(String... args) {

            // System.out.println("*********** Por genero F ***********");
            // estudianteService.consultarPorGenero("F").forEach(System.out::println);
            // System.out.println("*********** Por genero M ***********");
            // estudianteService.consultarPorGeneroTyped("M").forEach(System.out::println);

            // estudianteService.consultarPorRangoFechas(LocalDate.of(2000, 01, 01), LocalDate.of(2026, 05, 31))
            // .forEach(System.out::println);;

            System.out.println("Total estudiantes: " + estudianteService.consultarTotalEstudiantes());

            return 0;
        }

    }
}
