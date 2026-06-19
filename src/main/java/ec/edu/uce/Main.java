package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.MascotaService;
import ec.edu.uce.domain.model.Mascota;
import ec.edu.uce.domain.model.RegistroMedico;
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
        private MascotaService mascotaService;

        @Override
        public int run(String... args) {

            Mascota mas = new Mascota();
            mas.setNombre("Tamy");
            mas.setEspecie("Gato");
            
            RegistroMedico res = new RegistroMedico();
            res.setFechaConsulta(LocalDate.of(2024, 04, 24));
            res.setDiagnostico("Leve acumulación de sarro dental");
            res.setTratamiento("Aplicación de vacuna Quíntuple");
            res.setMascota(mas);

            RegistroMedico res1 = new RegistroMedico();
            res1.setFechaConsulta(LocalDate.of(2025, 01, 04));
            res1.setDiagnostico("Gastroenteritis aguda");
            res1.setTratamiento("Inyección de antiemético para detener los vómitos");
            res1.setMascota(mas);

            List<RegistroMedico> registroMedicos = new ArrayList<>();
            registroMedicos.add(res);
            registroMedicos.add(res1);

            mas.setRegistrosMedicos(registroMedicos);

            this.mascotaService.insertarMasc(mas);

            return 0;
        }

    }
}
