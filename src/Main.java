import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vet = new int[4];
        int somaPares = 0;


        for (int i = 0; i < 4; i++) {
            boolean entradaValida = false;
            while (!entradaValida) {
                try {
                    System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
                    vet[i] = sc.nextInt();
                    entradaValida = true;
                } catch (InputMismatchException e) {
                    System.err.println("Erro: Você não digitou um número inteiro válido.");
                    sc.nextLine();
                }
            }
        }

        for (int i = 0; i < 4; i++) {
            if (vet[i] % 2 == 0) {
                somaPares += vet[i];
            }
        }

        System.out.println("Soma dos números pares do array: " + somaPares);
        sc.close();
    }
}