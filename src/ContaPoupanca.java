public class ContaPoupanca extends Conta {

    public ContaPoupanca(int numero, int agencia, String titular, double saldo) {
        super(numero, agencia, titular, saldo);
    }

    public void exibirTipo() {
        IO.println("tipo: conta poupança");
    }

    @Override
    public double calcularTarifaMensal() {
        return 0.00;
    }
}
