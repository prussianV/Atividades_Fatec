import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Insira um número inteiro positivo");
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        for (int i = 0; i<=n;i++) {
            System.out.println(i);
        }
        while (n > 0){
            System.out.println(n);
            n--;
        }

    }
}