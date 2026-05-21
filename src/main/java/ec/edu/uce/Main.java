package ec.edu.uce;

import java.time.LocalDate;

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
            Estudiante e1 = new Estudiante();
            e1.setNombre("May");
            e1.setApellido("Flores");
            e1.setFechaNacimiento(LocalDate.of(2004,05,25));
            e1.setGenero("F");
            // estudianteService.guardar(e1);
            System.out.println("Estudiante guardado");

            System.out.println("Estudiante encontrado: " + estudianteService.buscar(2).getNombre() + 
            " con id: " + estudianteService.buscar(2).getId());

            Estudiante e2 = estudianteService.buscar(2);
            e2.setNombre("Polo");
            e2.setApellido("Marco");
            e2.setGenero("M");

            estudianteService.actualizar(e2);

            estudianteService.eliminar(6);

            return 0;
        }

    }
}
