import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double raio, area;

        System.out.println("Digite o raio do círculo:");
        raio = sc.nextDouble();

        area = Math.PI * Math.pow(raio, 2);

        System.out.printf("A área do círculo é: %.2f%n", area);

        sc.close();
    }
}