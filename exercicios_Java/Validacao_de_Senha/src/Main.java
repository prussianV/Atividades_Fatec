import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String senhaU = "";
        String senha = "123S";

        System.out.println("Insira a senha correta: ");
        do {
            senhaU = sc.nextLine();
        }while (!senha.equals(senhaU));
    }
}