package sistemabancariosimple.cuentas;

public interface Transferible {
    void transferir(double monto, CuentaBancaria destino);
}
