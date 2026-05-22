package ec.edu.uce;

import java.time.LocalDate;

import ec.edu.uce.domain.application.service.ProfesorService;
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
            Profesor e1 = new Profesor();
            e1.setNombre("Layla");
            e1.setApellido("Cevallos");
            e1.setFechaNacimiento(LocalDate.of(1995,01,28));
            e1.setGenero("F");
            profesorService.guardar(e1);
            System.out.println("Profesor guardado");

            System.out.println("Profesor encontrado: " + profesorService.buscar(1).getNombre() + 
            " con id: " + profesorService.buscar(1).getId());

            Profesor e2 = profesorService.buscar(4);
            e2.setNombre("Martin");
            e2.setApellido("Polo");
            e2.setGenero("M");
            e2.setFechaNacimiento(LocalDate.of(1990,04,01));

            profesorService.actualizar(e2);

            profesorService.eliminar(5);

            return 0;
        }

    }
}
