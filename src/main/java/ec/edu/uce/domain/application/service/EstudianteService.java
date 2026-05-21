package ec.edu.uce.domain.application.service;

import ec.edu.uce.domain.infrastructure.repository.EstudianteRepository;
import ec.edu.uce.domain.model.Estudiante;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class EstudianteService {

    @Inject
    private EstudianteRepository estudianteRepository;

    public void guardar(Estudiante estudiante){
        this.estudianteRepository.crear(estudiante);

    }

    public Estudiante buscar(Integer id){
        return this.estudianteRepository.seleccionarPorId(id);
    }

    public void actualizar(Estudiante estudiante){
        this.estudianteRepository.actualizar(estudiante);
    }

    public void eliminar(Integer id){
        this.estudianteRepository.eliminar(id);
    }
}
