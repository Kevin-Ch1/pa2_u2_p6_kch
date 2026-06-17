package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.Empresa;
import ec.edu.uce.domain.repository.EmpresaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class EmpresaService {
    
    @Inject
    private EmpresaRepository empresaRepository;

    @Transactional
    public void insertar(Empresa empresa){
        this.empresaRepository.insertar(empresa);
    }
}
