package sistemabancariosimple.cuentas;

public abstract class CuentaBancaria implements Transferible{

    private String numeroCuenta;
    private String titular;
    private double saldo;

    protected final void setNumeroCuenta(String numeroCuenta) {
        if (numeroCuenta != null && !numeroCuenta.isBlank()) {
            this.numeroCuenta = numeroCuenta;
        } else {
            throw new IllegalArgumentException("Número de cuenta inválido");
        }
    }

    protected final void setTitular(String titular) {
        if (titular != null && !titular.isBlank()) {
            this.titular = titular;
        } else {
            throw new IllegalArgumentException("Titular de cuenta inválido");
        }
    }

    protected final void setSaldo(double saldo) {
        if (Double.isNaN(saldo) || Double.isInfinite(saldo)) {
            throw new IllegalArgumentException("Saldo inválido");
        }
        this.saldo = saldo;
    }

    public final double getSaldo() {
        return this.saldo;
    }

    public final String getTitular() {
        return this.titular;
    }

    public final String getNumeroCuenta() {
        return this.numeroCuenta;
    }

    public final void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("Monto ingresado inválido");
        }
        saldo += monto;
    }

    public final double consultarSaldo() {
        // no le veo mucho sentido a este método porque al final de cuentas, es lo mismo que un getter
        // lo pongo por cumplir con las indicaciones
        return this.getSaldo();
    }

    protected CuentaBancaria(String titular, String numeroCuenta, double saldo) {
        this.setNumeroCuenta(numeroCuenta);
        this.setTitular(titular);
        this.setSaldo(saldo);
    }

    public abstract void retirar(double monto);
    
    @Override
    public void transferir(double monto, CuentaBancaria destino){
        if (destino == null) throw new IllegalArgumentException("Cuenta destino inválida");
        if (destino == this) throw new IllegalArgumentException("No se puede transferir a la misma cuenta");
        
        this.retirar(monto);
        destino.depositar(monto);
    }
}
