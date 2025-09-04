import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Descubra a soma dos números pares de seu número");
        int num = sc.nextInt();
        int conc = 0;

        for (int i = 1;i<num;i++) {

            if (i % 2 == 0) {
                conc = conc + i;
            }
        }

        System.out.println(conc);
    }
}