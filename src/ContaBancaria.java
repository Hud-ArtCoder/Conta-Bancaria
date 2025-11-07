public class ContaBancaria {
    // Atributos (características do Conta)
    private String titular;
    private int numeroDaConta;
    private double saldo;

    // Construtor
    public ContaBancaria(String titular, int numeroDaConta) {
        this.titular = titular;
        this.numeroDaConta = numeroDaConta;
        this.saldo = 0;
    }

    // Getters e Settes

    public String getTitular() {
        return this.titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNumeroDaConta(){
         return this.numeroDaConta;
    }

    public void setNumeroDaConta(int numeroDaConta) {
        this.numeroDaConta = numeroDaConta;
    }

    public double getSaldo() {
        return saldo;
    }

    // Métodos Obrigatorios

    public void depositar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
            System.out.println("O Valor Atualizado é: " + valor);
        } else {
            System.out.println("O Valor está invalido.");
        }
    }

    public void exibirConta(){
        System.out.println("O saldo atual é de: "+this.saldo);
    }

    public void Sacar( double valor){
        if ( valor > 0){
            this.saldo -= valor;
            System.out.println("Sacou: " + valor);
        }

    }

    // Exibir Informaçoes

    public void ExibirInformações (){
        System.out.println("----------------- ");
        System.out.println("Nome do Cliente: " + this.titular);
        System.out.println("Número da conta: " + this.numeroDaConta);
        System.out.println("Saldo Atualizado do Cliente: " + this.saldo);
    }
}

