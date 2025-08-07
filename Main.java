public class Main {

    public static void main(String[] args) {

        Conta[] contas = new Conta[5];


        contas[0] = new Conta("João Silva", 1200.50);
        contas[1] = new Conta("Maria Souza", 850.00);
        contas[2] = new Conta("Pedro Santos", 2500.75);
        contas[3] = new Conta("Ana Oliveira", 990.20);
        contas[4] = new Conta("Carlos Pereira", 1500.00);

        System.out.println("Contas com saldo acima de R$ 1000:");

        //for = loop 
        //int = tipo, inteiro
        //i = variável
        //0 = início
        //conta = array
        //lenght = tamanho do array
        
        for (int i = 0; i < contas.length; i++) {

            if (contas[i].saldo > 1000.00) {
                System.out.println("Titular: " + contas[i].titular + ", Saldo: R$ " + contas[i].saldo);
            }
        }
    }
}

//double = tipo para números decimais

class Conta {
    String titular;
    double saldo;


    public Conta(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }
}

