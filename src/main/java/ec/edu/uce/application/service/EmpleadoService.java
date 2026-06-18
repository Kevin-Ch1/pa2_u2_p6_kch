package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Empleado;
import ec.edu.uce.domain.repository.EmpleadoRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EmpleadoService {

    @Inject
    private EmpleadoRepository empleadoRepository;

    @Transactional
    public void insertar(Empleado empleado){
        // Ciudadano c = new Ciudadano();
        //     c.setNombre("Ana Naranjo");
        //     c.setFechaNacimiento(LocalDateTime.of(2004, 9, 8, 8, 0));
        //     this.ciudadanoService.insertar(c);
        //     c.setNombre("Maria");
        //     empleado.setCiudadano(c);
        this.empleadoRepository.insertar(empleado);
    }

}
