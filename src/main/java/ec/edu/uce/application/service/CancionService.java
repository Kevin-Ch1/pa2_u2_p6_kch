package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Cancion;
import ec.edu.uce.domain.repository.CancionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CancionService {
    
    @Inject
    private CancionRepository cancionRepository;

    public void insertar(Cancion cancion){
        this.cancionRepository.insertar(cancion);
    }

    public Cancion buscarPorId(Integer id){
        return this.cancionRepository.seleccionarPorId(id);
    }
}
