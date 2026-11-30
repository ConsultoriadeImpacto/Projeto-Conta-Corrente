public class ContaPoupanca extends Conta {
    private final double taxaRendimento;

    public ContaPoupanca(String titular, double saldoInicial, double taxaRendimento) {
        super(titular, saldoInicial);
        if (taxaRendimento < 0) {
            throw new IllegalArgumentException("A taxa de rendimento não pode ser negativa.");
        }
        this.taxaRendimento = taxaRendimento;
    }

    public double getTaxaRendimento() {
        return taxaRendimento;
    }

    public void render() {
        double rendimento = saldo * taxaRendimento;
        saldo += rendimento;
        System.out.printf("Rendimento de R$ %.2f aplicado (%.2f%%).%n", rendimento, taxaRendimento * 100);
    }

    @Override
    public void exibirExtrato() {
        System.out.println("--- Extrato Conta Poupança ---");
        System.out.println("Titular: " + getTitular());
        System.out.printf("Saldo: R$ %.2f%n", saldo);
        System.out.printf("Taxa de rendimento: %.2f%%%n", taxaRendimento * 100);
    }
}
