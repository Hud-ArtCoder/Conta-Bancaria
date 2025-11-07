//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ContaBancaria cb1 = new ContaBancaria("Hudson",12345);
        cb1.exibirConta();
        cb1.depositar(600.00);
        cb1.exibirConta();
        cb1.Sacar(300.00);
        cb1.exibirConta();
        cb1.ExibirInformações();

        ContaBancaria cb2 = new ContaBancaria("Matheus",54321);
        cb2.exibirConta();
        cb2.depositar(3000.00);
        cb2.exibirConta();
        cb2.Sacar(1000.00);
        cb2.exibirConta();
        cb2.ExibirInformações();

    }
}