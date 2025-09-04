public class Main {
    public static void main(String[] args) {
        System.out.println("Multiplos de 3");
        for (int i = 1; i<101;i++){
            if (i % 3 == 0){
                System.out.println(i);
            }
        }
        System.out.println("Multiplos de 5");
        for (int x = 1; x<101;x++){
            if (x % 5 == 0){
                System.out.println(x);
            }
        }
    }
}