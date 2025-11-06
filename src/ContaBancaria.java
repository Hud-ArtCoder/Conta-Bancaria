public class ContaBancaria {
    // Atributos (características do Conta)
    private String titular;
    private int numeroDaConta;
    private double saldo;
    private double valor;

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

    public void depositar() {
        if (this.valor > 0) {
            System.out.println("O Valor Atualizado é !" + valor);
        } else {
            System.out.println("O Valor já está ligado.");
        }
    }
}

