import java.util.Scanner;
import java.util.ArrayList;

public class SepararParesImpares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[20];
        ArrayList<Integer> pares = new ArrayList<>();
        ArrayList<Integer> impares = new ArrayList<>();

        
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
            numeros[i] = sc.nextInt();

           
            if (numeros[i] % 2 == 0) {
                pares.add(numeros[i]);
            } else {
                impares.add(numeros[i]);
            }
        }

        
        System.out.println("\nVetor completo:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }

        
        System.out.println("\n\nVetor de números pares:");
        for (int n : pares) {
            System.out.print(n + " ");
        }

        
        System.out.println("\n\nVetor de números ímpares:");
        for (int n : impares) {
            System.out.print(n + " ");
        }

        System.out.println("\n\nPrograma encerrado!");
        sc.close();
    }
}
