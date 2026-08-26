public class ContaPJ extends Conta {

    public ContaPJ(int numero, int agencia, String titular, double saldo) {
        super(numero, agencia, titular, saldo);
    }

    public void exibirTipo() {
        IO.println("tipo: conta PJ");
    }


    @Override
    public void sacar(double valor) {
        saldo -= valor + 1.50;
    }

    @Override
    public double calcularTarifaMensal() {
        return 20.00;
    }
}
