public class Main {
    public static void main(String[] args) {
        ContaCorrente ccAna = new ContaCorrente("Ana", 500.0, 300.0);
        ContaPoupanca cpBruno = new ContaPoupanca("Bruno", 1000.0, 0.05);
        ContaCorrente ccMarina = new ContaCorrente("Marina", 400.50, 100.0);
        ContaPoupanca cpJairo = new ContaPoupanca("Jairo", 500.20, 0.05);

        exibirTitulo("CONTA CORRENTE - ANA");
        ccAna.exibirExtrato();
        System.out.println("Tentativa de saque de R$ 700,00:");
        ccAna.sacar(700.0);
        System.out.println("Tentativa de saque de R$ 200,00:");
        ccAna.sacar(200.0);
        ccAna.exibirExtrato();

        exibirTitulo("CONTA POUPANÇA - BRUNO");
        cpBruno.exibirExtrato();
        cpBruno.depositar(500.0);
        cpBruno.render();
        System.out.println("Tentativa de saque de R$ 2.000,00:");
        cpBruno.sacar(2000.0);
        cpBruno.exibirExtrato();

        exibirTitulo("CONTA CORRENTE - MARINA");
        ccMarina.exibirExtrato();

        exibirTitulo("CONTA POUPANÇA - JAIRO");
        cpJairo.exibirExtrato();
    }

    private static void exibirTitulo(String titulo) {
        System.out.println();
        System.out.println("========================================");
        System.out.println(titulo);
        System.out.println("========================================");
    }
}
