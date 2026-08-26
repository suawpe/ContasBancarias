import java.util.Scanner;

void main() {

    Scanner sc = new Scanner(System.in);

    ContaCorrente cc = new ContaCorrente(1, 100, "andre de oliveira", 1000);
    ContaPoupanca cpo = new ContaPoupanca(2, 100, "maria torres", 2000);
    ContaPJ pj = new ContaPJ(3, 100, "empresa do pedroca", 5000);

    int opcao;

    do {
        IO.println("\n banco dom pedro");
        IO.println("1 - conta corrente");
        IO.println("2 - conta poupanca");
        IO.println("3 - conta pj");
        IO.println("0 - sair");
        IO.println("escolha uma conta:");

        opcao = sc.nextInt();

        Conta conta;

        if (opcao == 1) {
            conta = cc;
        } else if (opcao == 2) {
            conta = cpo;
        } else if (opcao == 3) {
            conta = pj;
        } else if (opcao == 0) {
            IO.println("saindo...");
            break;
        } else {
            IO.println("opcao invalida!");
            continue;
        }

        int operacao;

        do {
            IO.println("\n sua conta");
            conta.exibirTitular();
            IO.println("1 - depositar");
            IO.println("2 - sacar");
            IO.println("3 - exibir saldo");
            IO.println("4 - exibir tarifa mensal");
            IO.println("0 - voltar");
            IO.println("escolha uma opcao:");

            operacao = sc.nextInt();

            if (operacao == 1) {

                IO.println("digite o valor do deposito:");
                double valor = sc.nextDouble();

                conta.depositar(valor);
                IO.println("deposito realizado!");

            } else if (operacao == 2) {

                IO.println("digite o valor do saque:");
                double valor = sc.nextDouble();

                conta.sacar(valor);
                IO.println("saque realizado!");

            } else if (operacao == 3) {

                conta.exibirSaldo();

            } else if (operacao == 4) {

                IO.println("tarifa mensal: r$ " + conta.calcularTarifaMensal());

            } else if (operacao != 0) {

                IO.println("opcao invalida!");
            }

        } while (operacao != 0);

    } while (opcao != 0);
}
