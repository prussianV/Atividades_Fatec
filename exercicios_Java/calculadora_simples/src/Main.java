import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double n1,n2;
        System.out.println("Insira a operação: /,*,-,+");
        String op = sc.nextLine();
        System.out.println("Insira o primeiro número:");
        n1 = sc.nextDouble();
        System.out.println("Insira o segundo número:");
        n2 = sc.nextDouble();

        switch (op){
            case "/":
                System.out.println(n1/n2);
                break;
            case "*":
                System.out.println(n1*n2);
                break;
            case "+":
                System.out.println(n1+n2);
                break;
            case "-":
                System.out.println(n1-n2);

        }
    }
}