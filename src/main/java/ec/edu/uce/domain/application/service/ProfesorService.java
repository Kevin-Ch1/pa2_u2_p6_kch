package ec.edu.uce.domain.application.service;

import ec.edu.uce.domain.infrastructure.repository.ProfesorRepository;
import ec.edu.uce.domain.model.Profesor;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProfesorService {

    @Inject
    private ProfesorRepository profesorRepository;

    public void guardar(Profesor profesor){
        this.profesorRepository.crear(profesor);

    }

    public Profesor buscar(Integer id){
        return this.profesorRepository.seleccionarPorId(id);
    }

    public void actualizar(Profesor profesor){
        this.profesorRepository.actualizar(profesor);
    }

    public void eliminar(Integer id){
        this.profesorRepository.eliminar(id);
    }
}
