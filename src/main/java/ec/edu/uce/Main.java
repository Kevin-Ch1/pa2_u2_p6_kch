package ec.edu.uce;

import java.time.LocalDate;
import java.time.LocalDateTime;

import ec.edu.uce.application.service.CiudadanoService;
import ec.edu.uce.application.service.EstudianteService;
import ec.edu.uce.application.service.RegistroFiscalService;
import ec.edu.uce.domain.model.Ciudadano;
import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.model.Empresa;
import ec.edu.uce.domain.model.RegistroFiscal;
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
        private RegistroFiscalService registroFiscalService;

        @Override
        public int run(String... args) {

            RegistroFiscal rf = new RegistroFiscal();
            rf.setDireccionFiscal("Ejido");
            rf.setFechaInscripcion(LocalDate.now());
            rf.setIdentificadorFiscal("C001");

            registroFiscalService.insertar(rf);
            

            return 0;
        }

    }
}
