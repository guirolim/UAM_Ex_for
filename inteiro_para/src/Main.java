import java.util.Scanner;
public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int num, i;

        System.out.println("Digite um numero:");
        num = sc.nextInt();

        for (i = 1; i <= num; i++) {
            System.out.println(i);
        }

        sc.close();
    }
}