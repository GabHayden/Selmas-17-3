package exercicio03;

import java.util.Scanner;

public class Main {
    static BilheteUnico[] bilhete = new BilheteUnico[3]; //global

    static Scanner sc = new Scanner(System.in);

    static int index=0;//global

    public static void main(String[] args) {
        int opcao;

        do {
            System.out.println("[1] Cadastrar bilhete");
            System.out.println("[2] Cadastrar bilhete");
            System.out.println("[3] Consultar saldo");
            System.out.println("[4] Passar na catraca");
            System.out.println("[5] Finalizar");
            opcao = sc.nextInt();

            switch (opcao){
                case 1 -> cadastrar();
            }
        }while (opcao !=5);

    }

    private static void cadastrar() {
        String name;
        long cpf;
        String tipoTarifa;
    }
}
