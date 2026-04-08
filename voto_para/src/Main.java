import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int c1 = 0, c2 = 0, c3 = 0, c4 = 0;
        int nulos = 0, brancos = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Digite o voto (1-6): ");
            int voto = sc.nextInt();

            switch (voto) {
                case 1:
                    c1++;
                    break;
                case 2:
                    c2++;
                    break;
                case 3:
                    c3++;
                    break;
                case 4:
                    c4++;
                    break;
                case 5:
                    nulos++;
                    break;
                case 6:
                    brancos++;
                    break;
                default:
                    System.out.println("Voto inválido");
            }
        }

        System.out.println("Candidato 1: " + c1);
        System.out.println("Candidato 2: " + c2);
        System.out.println("Candidato 3: " + c3);
        System.out.println("Candidato 4: " + c4);
        System.out.println("Votos nulos: " + nulos);
        System.out.println("Votos em branco: " + brancos);

        double total = 10;
        System.out.println("Percentual de nulos: " + (nulos / total) * 100 + "%");
        System.out.println("Percentual de brancos: " + (brancos / total) * 100 + "%");

        sc.close();
    }
}