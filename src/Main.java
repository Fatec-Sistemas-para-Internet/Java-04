import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ContaBancaria contaBancaria = new ContaBancaria();
        boolean out = false;

        while(!contaBancaria.getIsActive()){
            System.out.println("==CADASTRE SUAS INFORMAÇÕES==");
            System.out.println();

            System.out.print("Digite o nome do titular: ");
            contaBancaria.setTitular(scan.nextLine());
            contaBancaria.setIsActive(true);
        }

        do {
            System.out.println("==BEM VINDO A SUA CONTA BANCÁRIA, " + contaBancaria.getTitular() + "==");
            System.out.println();
            System.out.println("Digite o procedimento desejado:");
            System.out.println("1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Exibir saldo");

            System.out.println();
            System.out.print("Opção: ");

            byte op = scan.nextByte();
            double valor;

            switch (op) {
                case 1:
                    System.out.print("Quanto você quer depositar? ");
                    valor = scan.nextDouble();
                    contaBancaria.depositar(valor);
                    break;

                case 2:
                    System.out.print("Quanto você quer sacar? ");
                    valor = scan.nextDouble();
                    contaBancaria.sacar(valor);
                    break;

                case 3:
                    contaBancaria.exibirSaldo();
                    break;

                default:
                    System.out.println("Digite valores entre 1 e 3, " + contaBancaria.getTitular());
            }

            System.out.println("Deseja continuar? (y, n): ");
            String input = scan.next();
            if(Objects.equals(input, "y")) {
                out = true;
            }

        }while(out);
    }
}