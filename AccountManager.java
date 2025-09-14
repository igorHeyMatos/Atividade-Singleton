import java.util.ArrayList;
import java.util.List;

public class AccountManager {
    private static AccountManager instancia;

    private List<Conta> contas;

    private static class Conta {
        String contaId;
        double saldo;

        Conta(String contaId, double saldo) {
            this.contaId = contaId;
            this.saldo = saldo;
        }
    }

    private AccountManager() {
        contas = new ArrayList<>();
    }

    public static AccountManager getInstance() {
        if (instancia == null) {
            instancia = new AccountManager();
        }
        return instancia;
    }

    public static AccountManager destruirAccountManager() {
        if (instancia != null) {
            instancia = null;
        }
        return instancia;
    }

    public void criarConta(String contaId, double saldoInicial) {
        for (Conta conta : contas) {
            if (conta.contaId.equals(contaId)) {
                System.out.println("Conta " + contaId + " já existente!");
                return;
            }
        }
        contas.add(new Conta(contaId, saldoInicial));
    }

    private Conta encontrarContaId(String contaId) {
        for (Conta conta : contas) {
            if (conta.contaId.equals(contaId)) {
                return conta;
            }
        }
        return null;
    }

    public void depositar(String contaId, double valor) {
        Conta conta = encontrarContaId(contaId);
        if (conta != null) {
            conta.saldo += valor;
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public void sacar(String contaId, double valor) {
        Conta conta = encontrarContaId(contaId);
        if (conta.saldo > valor) {
            conta.saldo -= valor;
        } else {
            System.out.println("Conta não encontrada!");
        }
    }

    public double verSaldo(String contaId) {
        Conta conta = encontrarContaId(contaId);
        if (conta != null) {
            return conta.saldo;
        } else {
            System.out.println("Conta não encontrada!");
            return 0;
        }
    }

    public void listarContasAtivas() {
        for (Conta conta : contas) {
            System.out.println("Conta: " + conta.contaId + " | Saldo: R$" + conta.saldo);
        }
    }

}