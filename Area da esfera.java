import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double raio, area;

        System.out.println("Digite o raio da bola:");
        raio = sc.nextDouble();

        area = 4 * Math.PI * Math.pow(raio, 2);

        System.out.printf("A área da esfera é: %.2f%n", area);

        sc.close();
    }
}