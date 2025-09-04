import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a base: ");
        int base = sc.nextInt();
        System.out.print("Digite o expoente: ");
        int exp = sc.nextInt();
        int resul = 1;
        for (int i = 0; i < exp; i++) {
            resul *= base;
        }
        System.out.println(resul);

    }
}
