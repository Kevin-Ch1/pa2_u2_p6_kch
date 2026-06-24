package ec.edu.uce;

import java.math.BigDecimal;

import ec.edu.uce.application.service.CuentaBancariaService;
import ec.edu.uce.application.service.TransferenciaService;
import ec.edu.uce.domain.model.CuentaBancaria;
import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;

@QuarkusMain
public class Main {

    public static void main(String[] args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {

        @Inject
        private CuentaBancariaService cbs;

        @Inject
        private TransferenciaService ts;

        @Override
        public int run(String... args) {

            CuentaBancaria cb1 = new CuentaBancaria();

            cb1.setNombrePropietario("Kevin");
            cb1.setNumCuenta("789456123");
            cb1.setMonto(BigDecimal.valueOf(500));
            // this.cbs.insertar(cb1);

            CuentaBancaria cb2 = new CuentaBancaria();

            cb2.setNombrePropietario("Ronald");
            cb2.setNumCuenta("123456789");
            cb2.setMonto(BigDecimal.valueOf(600));
            // this.cbs.insertar(cb2);

            CuentaBancaria cuentaOrigen = this.cbs.buscarPorNum(2);
            CuentaBancaria cuentaDestino = this.cbs.buscarPorNum(3);

            this.ts.realizarTransferencia(cuentaOrigen.getId(), cuentaDestino.getId(), BigDecimal.valueOf(150));

            return 0;
        }

    }
}
