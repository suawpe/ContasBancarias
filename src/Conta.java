public abstract class Conta {
    private int numero;
    private int agencia;
    private String titular;
    protected double saldo;

    public Conta(int numero, int agencia, String titular, double saldo) {
        this.numero = numero;
        this.agencia = agencia;
        this.titular = titular;
        this.saldo = saldo;

    }

    public void depositar(double valor) {
        saldo += valor;
    }

    public void sacar(double valor) {
        saldo -= valor;
    }

    public void exibirSaldo() {
        IO.println("saldo: R$ " + saldo);
    }


    public void exibirTitular() {
        IO.println("titular: " + titular);
    }

    public abstract double calcularTarifaMensal();
}
