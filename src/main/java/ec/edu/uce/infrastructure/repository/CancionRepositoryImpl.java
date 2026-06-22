package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Cancion;
import ec.edu.uce.domain.repository.CancionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class CancionRepositoryImpl implements CancionRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Cancion cancion) {
        this.em.persist(cancion);
    }

    @Override
    public Cancion seleccionarPorId(Integer id) {
        return this.em.find(Cancion.class, id);
    }

}
