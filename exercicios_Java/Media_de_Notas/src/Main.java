import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double num = 0;
        double conc = 0;
        double count = 0;
        while (num > -1){
            num = sc.nextDouble();
            conc = conc + num;
            count++;
        }
        System.out.println("A média das notas é: "+ conc / count);

    }
}