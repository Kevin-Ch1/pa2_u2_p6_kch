package ec.edu.uce;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import ec.edu.uce.application.service.AlumnoService;
import ec.edu.uce.application.service.ClienteService;
import ec.edu.uce.application.service.MateriaService;
import ec.edu.uce.domain.model.Alumno;
import ec.edu.uce.domain.model.Cliente;
import ec.edu.uce.domain.model.Materia;
import ec.edu.uce.domain.model.Pedido;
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
        private AlumnoService alumnoService;

        @Inject
        private MateriaService materiaService;

        @Override
        public int run(String... args) {
            // // Alumno que tomo dos materia
            // Alumno a1 = new Alumno();
            // a1.setNombre("Kevin");
            // a1.setMaterias(null);

            // Materia m1 = new Materia();
            // m1.setNombre("P. Avanzada");
            // m1.setNumeroCreditos(4);

            // Materia m2 = new Materia();
            // m2.setNombre("P. Web");
            // m2.setNumeroCreditos(2);

            // List<Materia> listaMaterias = List.of(m1, m2);

            // a1.setMaterias(listaMaterias);

            // // Insert mediante service Alumno
            // alumnoService.insertarAlum(a1);

            // Materia m3 = new Materia();
            // m3.setNombre("P. Distribuida");
            // m3.setNumeroCreditos(8);

            // Alumno a2 = new Alumno();
            // a2.setNombre("Julia");
            // a2.setMaterias(List.of(m3));

            // Alumno a3 = new Alumno();
            // a3.setNombre("Dayer");
            // a3.setMaterias(List.of(m3));

            // m3.setAlumnos(List.of(a2, a3));

            // materiaService.insertarMate(m3);

            // Consulta por id de materia

            // materiaService.buscarPorId(1).getAlumnos().forEach(System.out::println);

            Materia m = this.materiaService.buscarPorId(4);

            for (Alumno a : m.getAlumnos()) {
                System.out.println(a.getNombre());
            }

            // Consultar un alumno por id, imprimir todas las materias

            Alumno a = this.alumnoService.buscarPorId(2);

            for(Materia mc : a.getMaterias()){
                System.out.println(mc.getNombre());
            }


            return 0;
        }

    }
}
