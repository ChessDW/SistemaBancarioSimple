package sistemabancariosimple.cuentas;

public class CuentaCorriente extends CuentaBancaria{
    private static final double UMBRAL_ENDEUDAMIENTO = -500;
    
    public CuentaCorriente(String titular, String numeroCuenta, double saldo){
        super(titular, numeroCuenta, saldo);
    }
    
    @Override
    public void retirar(double monto){
        if(monto <= 0) throw new IllegalArgumentException("Monto a retirar inválido");
        double saldoFinal = this.getSaldo() - monto;
        if(saldoFinal < this.UMBRAL_ENDEUDAMIENTO){
            throw new IllegalArgumentException("Fondos insuficientes: se excede el límite de sobregiro permitido");
        }
        this.setSaldo(saldoFinal);
    }
}
