package view;
import java.util.Scanner;
import controller.ConverteController;

public class Principal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ConverteController cc = new ConverteController();

        System.out.print("Digite um número decimal (até 1000): ");
        int decimal = sc.nextInt();

        if (decimal < 0 || decimal > 1000) {
            System.out.println("Número inválido! Digite entre 0 e 1000.");
        } else {
            try {
                String binario = cc.decToBin(decimal);
                System.out.println("Binário: " + binario);
            } catch (Exception e) {
                System.out.println("Erro: " + e.getMessage());
            }
        }

        sc.close();
    }
}
