package sistemabancariosimple.cuentas;

public class CuentaAhorro extends CuentaBancaria{
    public CuentaAhorro(String titular, String numeroCuenta, double saldo){
        super(titular, numeroCuenta, saldo);
    }
    
    @Override
    public void retirar(double monto){
        if(monto <= 0) throw new IllegalArgumentException("Monto a retirar inválido");
        double saldoFinal = this.getSaldo() - monto;
        if(saldoFinal < 0){
            throw new IllegalArgumentException("Monto a retirar mayor que el saldo actual");
        }
        this.setSaldo(saldoFinal);
    }
    
    

}
