import java.util.Scanner;

public class MediaAlunos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] notas = new double[10][4];
        double[] medias = new double[10];
        int alunosAprovados = 0;

        
        for (int i = 0; i < 10; i++) {
            System.out.println("Aluno " + (i + 1) + ":");
            double soma = 0;
            for (int j = 0; j < 4; j++) {
                System.out.print("Digite a nota " + (j + 1) + ": ");
                notas[i][j] = sc.nextDouble();
                soma += notas[i][j];
            }
            medias[i] = soma / 4.0;
            if (medias[i] >= 7.0) {
                alunosAprovados++;
            }
        }

        
        System.out.println("\nMédias dos alunos:");
        for (int i = 0; i < medias.length; i++) {
            System.out.printf("Aluno %d: %.2f\n", i + 1, medias[i]);
        }

        
        System.out.println("\nNúmero de alunos com média maior ou igual a 7.0: " + alunosAprovados);

        System.out.println("\nPrograma encerrado!");
        sc.close();
    }
}
