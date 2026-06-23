package ec.edu.uce.domain.repository;


import ec.edu.uce.domain.model.CuentaBancaria;

public interface CuentaBancariaRepository {

    public void insertar(CuentaBancaria cuentaBancaria);

    public CuentaBancaria seleccionarPorId(Integer id);

    public void actualizarCuenta(CuentaBancaria cuentaBancaria);
}
