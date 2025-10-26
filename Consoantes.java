import java.util.Scanner;

public class Consoantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char[] caracteres = new char[10];
        int countConsoantes = 0;

        System.out.println("Digite 10 caracteres:");

        
        for (int i = 0; i < caracteres.length; i++) {
            System.out.print((i + 1) + "º caractere: ");
            String entrada = sc.next();
            caracteres[i] = entrada.charAt(0);
        }

        System.out.println("\nConsoantes digitadas:");
        for (char c : caracteres) {
            
            if (Character.isLetter(c)) {
                char cLower = Character.toLowerCase(c);
                if (cLower != 'a' && cLower != 'e' && cLower != 'i' && cLower != 'o' && cLower != 'u') {
                    System.out.print(c + " ");
                    countConsoantes++;
                }
            }
        }

        System.out.println("\nQuantidade de consoantes: " + countConsoantes);

        System.out.println("\nPrograma encerrado!");
        sc.close();
    }
}
