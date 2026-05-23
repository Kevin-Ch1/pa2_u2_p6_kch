package ec.edu.uce;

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

            System.out.println("*********** Todos los datos ***********");
            estudianteService.buscarTodos().forEach(System.out::println);

            System.out.println("*********** Consultando estudiante por Nombre ***********");
            estudianteService.consultarPorNombre("Kevin").forEach(System.out::println);

            System.out.println("*********** Consultando estudiante por Cedula ***********");
            System.out.println(estudianteService.consultarPorCedula("1778945612"));

            return 0;
        }

    }
}
