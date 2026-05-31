package ec.edu.uce;

import java.time.LocalDate;
import java.util.List;

import ec.edu.uce.domain.application.service.EstudianteService;
import ec.edu.uce.domain.application.service.ProfesorService;
import ec.edu.uce.domain.model.Estudiante;
import ec.edu.uce.domain.model.Profesor;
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
        private ProfesorService profesorService;

        @Override
        public int run(String... args) {

            System.out.println("************* Consultas Named Quey ************");

            System.out.println("############# Buscar por Materia ############");
            profesorService.consultarPorMateriaNamed("Cien%")
                    .forEach(System.out::println);

            System.out.println("############# Buscar por Rango de Nacimiento ############");
            profesorService
                    .consultarPorFechaNacimiento(LocalDate.of(1990, 01, 01), 
                    LocalDate.of(2000, 12, 31))
                    .forEach(System.out::println);

            System.out.println("############# Buscar por Rango de Salario ############");
            profesorService.consultarPorSalario(700.0, 850.0)
                    .forEach(System.out::println);

            return 0;
        }

    }
}
