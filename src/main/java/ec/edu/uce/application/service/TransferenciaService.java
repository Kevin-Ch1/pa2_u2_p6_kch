package ec.edu.uce.application.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import ec.edu.uce.domain.model.CuentaBancaria;
import ec.edu.uce.domain.model.Transferencia;
import ec.edu.uce.domain.repository.TransferenciaRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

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

    @Transactional
    public void realizarTransferencia(Integer numCuentaOrigen, Integer numCuentaDestino, BigDecimal monto) {

        CuentaBancaria cuentaOrigen = this.cbs.buscarPorNum(numCuentaOrigen);
        CuentaBancaria cuentaDestino = this.cbs.buscarPorNum(numCuentaDestino);

        if (cuentaOrigen.getMonto().compareTo(monto) >= 0) {
            BigDecimal retiroCuenta = cuentaOrigen.getMonto().subtract(monto);
            BigDecimal añadirCuenta = cuentaDestino.getMonto().add(monto);

            cuentaOrigen.setMonto(retiroCuenta);
            cuentaDestino.setMonto(añadirCuenta);

            this.cbs.actualizarCuenta(cuentaDestino);
            this.cbs.actualizarCuenta(cuentaOrigen);
            Transferencia tran = new Transferencia();
            tran.setFechaTransferencia(LocalDateTime.now());
            tran.setMontoTransferencia(monto);
            tran.setCuentaOrigen(cuentaOrigen);
            tran.setCuentaDestino(cuentaDestino);

            this.insertar(tran);
        } else {
            System.out.println("No hay saldo suficiente en la cuenta origen");
        }

    }

}
