package sistemabancariosimple;

import sistemabancariosimple.cuentas.*;

public class SistemaBancarioSimple {

    public static void main(String[] args) {

        try {
            GestorBanco gestor = new GestorBanco();

            CuentaBancaria allan = new CuentaAhorro(
                    "Allan",
                    "CA001",
                    1500.00
            );

            CuentaBancaria andres = new CuentaAhorro(
                    "Andrés",
                    "CA002",
                    3200.00
            );

            CuentaBancaria jeremy = new CuentaCorriente(
                    "Jeremy",
                    "CC001",
                    800.00
            );

            CuentaBancaria marvin = new CuentaCorriente(
                    "Marvin",
                    "CC002",
                    -200.00
            );

            CuentaBancaria sofia = new CuentaAhorro(
                    "Sofía",
                    "CA003",
                    5000.00
            );

            gestor.agregarCuenta(allan);
            gestor.agregarCuenta(sofia);
            gestor.agregarCuenta(andres);
            gestor.agregarCuenta(marvin);
            gestor.agregarCuenta(jeremy);

            gestor.mostrarCuentas();
            gestor.ordenarPorSaldo();
            System.out.println();
            gestor.mostrarCuentas();
        } catch (IllegalArgumentException error) {
            System.out.println(error.getMessage());
        } catch (IllegalStateException error) {
            System.out.println(error.getMessage());
        } catch (Exception error) {
            System.out.println("Ha habido un error inesperado: " + error.getLocalizedMessage());
        }

    }

}
