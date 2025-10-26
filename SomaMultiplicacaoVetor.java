import java.util.Scanner;

public class SomaMultiplicacaoVetor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[5];
        int soma = 0;
        int produto = 1;
       
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Digite o " + (i + 1) + "º número: ");
            numeros[i] = sc.nextInt();
            soma += numeros[i];
            produto *= numeros[i];
        }

       
        System.out.println("\nNúmeros digitados:");
        for (int n : numeros) {
            System.out.print(n + " ");
        }

        
        System.out.println("\n\nSoma dos números: " + soma);
        System.out.println("Multiplicação dos números: " + produto);

        System.out.println("\nPrograma encerrado!");
        sc.close();
    }
}
