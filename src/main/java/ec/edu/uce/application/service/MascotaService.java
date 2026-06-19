package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Mascota;
import ec.edu.uce.domain.repository.MascotaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class MascotaService {
    

    @Inject
    private MascotaRepository mascotaRepository;

    public void insertarMasc(Mascota mascota){
        this.mascotaRepository.insertar(mascota);
    }
}
