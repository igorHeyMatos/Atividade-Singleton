public class Cliente {
    private String contaId;
    private String nome;
    private AccountManager accountManager;

    public Cliente(String contaId, String nome, double saldoInicial) {
        this.contaId = contaId;
        this.nome = nome;
        this.accountManager = AccountManager.getInstance();
        this.accountManager.criarConta(contaId, saldoInicial);
    }

    public void depositar(double valor) {
        accountManager.depositar(contaId, valor);
    }

    public void sacar(double valor) {
        accountManager.sacar(contaId, valor);
    }

    public void verSaldo() {
        double saldo = accountManager.verSaldo(contaId);
        System.out.println(saldo);
    }

    public String getContaId() {
        return contaId;
    }

    public String getNome() {
        return nome;
    }
}
