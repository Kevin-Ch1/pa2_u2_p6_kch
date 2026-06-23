package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class TransferenciaService {

    @Inject
    private TransferenciaRepository transferenciaRepository;
    @Inject
    private CuentaBancariaService cbs;

    public void insertar(Transferencia transferencia) {
        this.transferenciaRepository.insertar(transferencia);
    }

    public Transferencia buscarPorId(Integer id) {
        return this.transferenciaRepository.seleccionarPorId(id);
    }

    public void realizarTransferencia(CuentaBancaria cuentaOrigen, CuentaBancaria cuentaDestino, BigDecimal monto) {
        if (cuentaOrigen.getMonto().compareTo(monto) > 0) {
            BigDecimal retiroCuenta = cuentaOrigen.getMonto().subtract(monto);
            BigDecimal añadirCuenta = cuentaDestino.getMonto().add(monto);

            cuentaOrigen.setMonto(retiroCuenta);
            cuentaDestino.setMonto(añadirCuenta);

            this.cbs.actualizarCuenta(cuentaDestino);
            this.cbs.actualizarCuenta(cuentaOrigen);
        }

        Transferencia tran = new Transferencia();
        tran.setFechaTransferencia(LocalDateTime.now());
        tran.setMontoTransferencia(BigDecimal.valueOf(200));
        tran.setCuentaOrigen(cuentaOrigen);
        tran.setCuentaDestino(cuentaDestino);

        this.insertar(tran);

    }

}
