package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import ec.edu.uce.domain.application.service.ProfesorService;
import ec.edu.uce.domain.model.Profesor;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import jakarta.persistence.criteria.LocalDateField;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private ProfesorService profesorService;

        @Override
        public int run(String... args) {
            
            // Profesor p = new Profesor();
            
            // p.setNombre("Fernanda");
            // p.setApellido("Matildez");
            // p.setGenero("F");
            // p.setCedula("1762348012");
            // p.setMateria("Matematicas");
            // p.setSueldo(900.0);
            // p.setFechaNacimiento(LocalDate.of(1997, 12, 12));

            // profesorService.guardar(p);

            profesorService.consultarPorMateria("Cien%").forEach(System.out::println);
            
            profesorService.consultarPorGenero("F").forEach(System.out::println);

            
            return 0;
        }

    }
}
