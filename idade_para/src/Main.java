import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        int cont = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Idade: ");
            int idade = sc.nextInt();

            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            if (idade > 50) {
                soma += altura;
                cont++;
            }
        }

        if (cont > 0) {
            System.out.println("Média: " + (soma / cont));
        } else {
            System.out.println("Nenhuma pessoa com mais de 50 anos");
        }

        sc.close();
    }
}