import java.util.Scanner;

public class NotasEMedia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[] notas = new double[4];
        double soma = 0;

        
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Digite a " + (i + 1) + "ª nota: ");
            notas[i] = sc.nextDouble();
            soma += notas[i];
        }

        
        double media = soma / notas.length;

        System.out.println("\nNotas digitadas:");
        for (double n : notas) {
            System.out.print(n + " ");
        }

        System.out.printf("\nMédia das notas: %.2f\n", media);

        System.out.println("\nPrograma encerrado!");
        sc.close();
    }
}
