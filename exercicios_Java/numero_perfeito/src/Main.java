import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Descubra se seu número é perfeito");
        System.out.println("Insira um número");

        int num = sc.nextInt();
        int conc = 0;
        for (int i = 1; i<=num/2;i++){

            if (num % i == 0){
                conc = conc + i;
            }

        }
        if (conc == num){
            System.out.println("Numero perfeito");
        }else {
            System.out.println("Numero imperfeito");
        }


    }
}