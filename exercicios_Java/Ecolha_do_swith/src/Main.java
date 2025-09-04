import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1,n2;
        boolean chave = true;

        do {
            System.out.println("Insira o primeiro número");
            n1 = sc.nextDouble();
            System.out.println("Insira o segundo número");
            n2 = sc.nextDouble();

            System.out.println("1 - Somar dois números");
            System.out.println("2 - Subtrair dois números");
            System.out.println("3 - Multiplicar dois números");
            System.out.println("4 - Dividir dois números");
            System.out.println("0 - Sair");
            int op = sc.nextInt();

            switch (op){
                case 1:
                    System.out.println(n1+n2);
                    break;
                case 2:
                    System.out.println(n1-n2);
                    break;
                case 3:
                    System.out.println(n1*n2);
                    break;
                case 4:
                    System.out.println(n1/n2);
                    break;
                case 0:
                    chave = false;
                    System.out.println("Finalizando Sistema");
                    break;
            }
        }while(chave);
    }
}