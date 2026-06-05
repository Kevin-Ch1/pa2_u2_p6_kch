package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.ProfesorService;
import ec.edu.uce.domain.model.Profesor;
import ec.edu.uce.domain.repository.ProfesorRepository;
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

            System.out.println("############ Lista profesores ############");
            profesorService.buscarTodosCriteria().forEach(System.out::println);

            System.out.println("############ Lista profesores por nombre ############");
            profesorService.buscarPorGeneroCriteria("F").forEach(System.out::println);

            System.out.println("############ Criteria Dinamico ############");
            profesorService.buscarPorDinamicoCriteria("Fernanda", "Matildez").forEach(System.out::println);
            profesorService.buscarPorDinamicoCriteria(null, "Matildez").forEach(System.out::println);
            profesorService.buscarPorDinamicoCriteria("Fernanda", null).forEach(System.out::println);
            profesorService.buscarPorDinamicoCriteria(null, null).forEach(System.out::println);

            return 0;
        }

    }
}
