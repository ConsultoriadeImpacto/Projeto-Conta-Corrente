public class ContaCorrente extends Conta {
    private final double limite;

    public ContaCorrente(String titular, double saldoInicial, double limite) {
        super(titular, saldoInicial);
        if (limite < 0) {
            throw new IllegalArgumentException("O limite não pode ser negativo.");
        }
        this.limite = limite;
    }

    public double getLimite() {
        return limite;
    }

    @Override
    public void sacar(double valor) {
        if (valor <= 0) {
            System.out.println("O saque deve ser maior que zero!");
            return;
        }
        if (valor > saldo + limite) {
            System.out.println("Limite excedido!");
            return;
        }
        saldo -= valor;
        System.out.printf("Saque de R$ %.2f realizado.%n", valor);
    }

    @Override
    public void exibirExtrato() {
        System.out.println("--- Extrato Conta Corrente ---");
        System.out.println("Titular: " + getTitular());
        System.out.printf("Saldo: R$ %.2f%n", saldo);
        System.out.printf("Limite: R$ %.2f%n", limite);
    }
}
