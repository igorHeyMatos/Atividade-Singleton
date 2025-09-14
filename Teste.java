public class Teste {
    public static void main(String[] args) {

        Cliente cliente1 = new Cliente("contaTeste", "Usuario Teste", 100);
        Cliente cliente2 = new Cliente("contaTeste2", "Usuario Teste 2", 200);

        AccountManager accountManager = AccountManager.getInstance();

        accountManager.listarContasAtivas();

        cliente1.depositar(100);
        cliente2.depositar(200);

        cliente1.sacar(30);
        cliente2.sacar(40);

        cliente1.verSaldo();
        cliente2.verSaldo();

        accountManager.listarContasAtivas();
    }
}
