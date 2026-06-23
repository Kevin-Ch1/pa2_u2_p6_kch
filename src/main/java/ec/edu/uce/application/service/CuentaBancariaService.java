package ec.edu.uce.application.service;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.repository.CuentaBancariaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class CuentaBancariaService {

    @Inject
    private CuentaBancariaRepository cuentaBancariaRepository;

    public void insertar(CuentaBancaria cuentaBancaria){
        this.cuentaBancariaRepository.insertar(cuentaBancaria);
    }

    public CuentaBancaria buscarPorNum(Integer id){
        return this.cuentaBancariaRepository.seleccionarPorId(id);
    }

    public void actualizarCuenta(CuentaBancaria cuentaBancaria){
        this.cuentaBancariaRepository.actualizarCuenta(cuentaBancaria);
    }


}
