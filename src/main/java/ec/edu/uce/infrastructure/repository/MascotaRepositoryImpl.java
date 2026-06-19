package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Mascota;
import ec.edu.uce.domain.repository.MascotaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class MascotaRepositoryImpl implements MascotaRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Mascota mascota) {
        this.em.persist(mascota);
    }

}
