import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double raio, altura, area;

        System.out.println("Digite o raio do tubo:");
        raio = sc.nextDouble();

        System.out.println("Digite a altura do tubo:");
        altura = sc.nextDouble();

        area = 2 * Math.PI * raio * altura;

        System.out.printf("A área total do tubo é: %.2f%n", area);

        sc.close();
    }
}