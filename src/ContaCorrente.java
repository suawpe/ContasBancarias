public class ContaCorrente extends Conta {

    public ContaCorrente(int numero, int agencia, String titular, double saldo) {
        super(numero, agencia, titular, saldo);
    }

    public void exibirTipo() {
        IO.println("tipo: conta corrente");
    }

    @Override
    public double calcularTarifaMensal() {
        return 12.00;
    }
}
