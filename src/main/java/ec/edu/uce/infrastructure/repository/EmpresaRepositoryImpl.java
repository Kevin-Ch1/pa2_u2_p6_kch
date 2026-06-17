package ec.edu.uce.infrastructure.repository;

import ec.edu.uce.domain.model.Empresa;
import ec.edu.uce.domain.repository.EmpresaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;

@ApplicationScoped
@Transactional
public class EmpresaRepositoryImpl implements EmpresaRepository{

    @Inject
    private EntityManager em;

    @Override
    public void insertar(Empresa empresa) {
        this.em.persist(empresa);
    }

}
