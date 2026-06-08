package sistemabancariosimple;

import sistemabancariosimple.cuentas.*;
import java.util.List;
import java.util.ArrayList;

public class GestorBanco {

    private List<CuentaBancaria> cuentas;

    public GestorBanco() {
        this.cuentas = new ArrayList<>();
    }

    public final void agregarCuenta(CuentaBancaria cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("Cuenta bancaria inválida");
        }
        if (buscarCuenta(cuenta.getNumeroCuenta()) != null) {
            throw new IllegalArgumentException("La cuenta ya existe");
        }
        this.cuentas.add(cuenta);
    }

    public final void mostrarCuentas() {
        if (cuentas.isEmpty()) {
            throw new IllegalStateException("No hay cuentas disponibles");
        }
        for (CuentaBancaria c : cuentas) {
            System.out.printf("Cuenta N°: %s | Tipo de Cuenta: %s | Titular: %s | Saldo total: %.2f\n", c.getNumeroCuenta(), c.getClass().getSimpleName(), c.getTitular(), c.getSaldo());
        }
    }

    public final CuentaBancaria buscarCuenta(String numeroCuenta) {
        if (numeroCuenta == null || numeroCuenta.isBlank()) {
            throw new IllegalArgumentException("Número de cuenta inválido");
        }

        if (cuentas.isEmpty()) {
            return null;
        }

        for (CuentaBancaria c : cuentas) {
            if (c.getNumeroCuenta().equals(numeroCuenta)) {
                return c;
            }
        }

        return null;
    }

    public final double calcularFondosTotales() {
        if (cuentas.isEmpty()) {
            return 0;
        }
        double sum = 0;
        for (CuentaBancaria c : cuentas) {
            sum += c.getSaldo();
        }
        return sum;
    }
    
    public final void ordenarPorSaldo(){
        cuentas.sort(
                (c1, c2) -> Double.compare(c2.getSaldo(),c1.getSaldo())
        );
    }
}
