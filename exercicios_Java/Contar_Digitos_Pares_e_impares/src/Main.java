import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Descubra quantos pares e impares tem seu número");
        int num = sc.nextInt();
        int contP = 0;
        int contI = 0;


        for (int i = 1;i<num;i++){

            if (i % 2 == 0){
                contP++;
                System.out.println(contP);
            }else {
                contI++;
            }

        }

        System.out.println("Qtd números pares: "+ (contP+1));
        System.out.println("Qtd números impares: "+ contI);

    }
}