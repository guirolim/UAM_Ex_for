import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int maior50 = 0;
        int contAltura = 0;
        double somaAltura = 0;
        int abaixo40 = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.println("Pessoa " + i);

            System.out.print("Idade: ");
            int idade = sc.nextInt();

            System.out.print("Altura: ");
            double altura = sc.nextDouble();

            System.out.print("Peso: ");
            double peso = sc.nextDouble();


            if (idade > 50) {
                maior50++;
            }

            if (idade >= 10 && idade <= 20) {
                somaAltura += altura;
                contAltura++;
            }
            
            if (peso < 40) {
                abaixo40++;
            }
        }

        System.out.println("Quantidade > 50 anos: " + maior50);

        if (contAltura > 0) {
            System.out.println("Média das alturas (10 a 20 anos): " + (somaAltura / contAltura));
        } else {
            System.out.println("Não há pessoas entre 10 e 20 anos");
        }

        System.out.println("Porcentagem abaixo de 40kg: " + (abaixo40 * 100.0 / 10) + "%");

        sc.close();
    }
}