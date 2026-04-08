import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int aprovados = 0, exame = 0, reprovados = 0;
        double somaMedias = 0;

        for (int i = 1; i <= 6; i++) {
            System.out.println("Aluno " + i);

            System.out.print("Nota 1: ");
            double n1 = sc.nextDouble();

            System.out.print("Nota 2: ");
            double n2 = sc.nextDouble();

            double media = (n1 + n2) / 2;
            somaMedias += media;

            System.out.println("Média: " + media);

            if (media <= 3) {
                System.out.println("REPROVADO");
                reprovados++;
            } else if (media < 7) {
                System.out.println("EXAME");
                exame++;
            } else {
                System.out.println("APROVADO");
                aprovados++;
            }

            System.out.println();
        }

        System.out.println("Total de aprovados: " + aprovados);
        System.out.println("Total de exame: " + exame);
        System.out.println("Total de reprovados: " + reprovados);
        System.out.println("Média da classe: " + (somaMedias / 6));

        sc.close();
    }
}