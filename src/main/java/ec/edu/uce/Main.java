package ec.edu.uce;

import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EmpleadoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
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
        private CiudadanoService ciudadanoService;
        
        @Inject
        private EmpleadoService empleadoService;

        @Override
        public int run(String... args) {

            //Crear un nuevo ciudadano con service, settear con un nuevo empleado con service 

            Ciudadano c = new Ciudadano();

            c.setNombre("Nuevo ");
            c.setFechaNacimiento(LocalDateTime.of(2004, 9, 8, 8, 0));
            // this.ciudadanoService.insertar(c);


            Empleado e = new Empleado();
            e.setCiudadano(c);
            e.setFechaIngreso(LocalDateTime.of(2024, 8, 2, 9, 0));
            e.setSalario(null);
            this.empleadoService.insertar(e);



            return 0;
        }

    }
}
