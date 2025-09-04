import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Calcule o fatorial de um número");
        int num = sc.nextInt();
        int conc = num;
            for (int i = num-1; i>0;i--){
                conc =  conc*i;
            }
        System.out.println("O fatorial do número é "+conc);
    }
}