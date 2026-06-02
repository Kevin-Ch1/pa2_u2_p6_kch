package ec.edu.uce;

import ec.edu.uce.application.service.EstudianteService;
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

            // estudianteService.buscarTodosCriteria().forEach(System.out::println);

            // estudianteService.buscarPorNombreCriteria("Polo").forEach(System.out::println);
            
            estudianteService.buscarPorDinamicoCriteria("Kevin", "Chicaiza").forEach(System.out::println);
            estudianteService.buscarPorDinamicoCriteria(null, "Chicaiza").forEach(System.out::println);
            estudianteService.buscarPorDinamicoCriteria("Kevin", null).forEach(System.out::println);
            estudianteService.buscarPorDinamicoCriteria(null, null).forEach(System.out::println);

            return 0;
        }

    }
}
