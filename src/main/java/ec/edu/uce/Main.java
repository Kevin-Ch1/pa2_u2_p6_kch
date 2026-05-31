package ec.edu.uce;

import ec.edu.uce.domain.application.service.EstudianteService;
import ec.edu.uce.domain.application.service.ProfesorService;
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

            System.out.println("*********** Native Query ***********");
            profesorService.buscarTodosNative().forEach(System.out::println);

            System.out.println("*********** Mayor Salario ***********");
            profesorService.consultarMayorSueldo(2).forEach(System.out::println);;

            System.out.println("*********** Promedio salario ***********");
            System.out.println("El promedio salario de Profesores: " + profesorService.consultarPromedioSalario());
            
            System.out.println("*********** Constar por apellido ***********");
            profesorService.consultarPorApellido("P%").forEach(System.out::println);;

            return 0;
        }

    }
}
