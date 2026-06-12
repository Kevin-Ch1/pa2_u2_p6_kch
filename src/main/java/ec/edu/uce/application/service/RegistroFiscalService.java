package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.RegistroFiscal;
import ec.edu.uce.domain.repository.RegistroFiscalRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class RegistroFiscalService {

    @Inject
    private RegistroFiscalRepository registroFiscalRepository;

    public void insertar(RegistroFiscal registroFiscal ){
        this.registroFiscalRepository.insertar(registroFiscal);
    }

}
