package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.RegistroFiscal;
import ec.edu.uce.domain.repository.RegistroFiscalRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class RegistroFiscalRepositoryImpl implements RegistroFiscalRepository {

    @Inject
    private EntityManager em;

    @Override
    public void insertar(RegistroFiscal registroFiscal) {
        this.em.persist(registroFiscal);
    }

}
