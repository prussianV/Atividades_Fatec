import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Descubra se seu número é primo!");
        int number = sc.nextInt();
        int count = 0;



        for (int i = 1; i<=number;i++){
            if (number % i == 0){
                count++;
                System.out.println(count);
            }
        }
        if (count > 2 || number == 2){
            System.out.println("Seu número não é primo");
        }else{
            System.out.println("Seu número é primo");
        }


    }
}