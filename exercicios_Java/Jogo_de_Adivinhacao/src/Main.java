import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner sc = new Scanner(System.in);
        int Nrandom = random.nextInt(101);
        System.out.println("Descubra o número!");

        while (true) {
            int numslc = sc.nextInt();
            if (numslc == Nrandom){
                System.out.println("Acertou!!");
            }else if (numslc<Nrandom){
                System.out.println("Abaixo");
            } else {
                System.out.println("Acima");
            }
        }
    }
}