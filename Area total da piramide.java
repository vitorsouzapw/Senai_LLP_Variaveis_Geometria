import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double base, apotema, area;

        System.out.println("Digite o lado da base:");
        base = sc.nextDouble();

        System.out.println("Digite a apótema:");
        apotema = sc.nextDouble();

        area = Math.pow(base, 2) + (2 * base * apotema);

        System.out.printf("A área total da pirâmide é: %.2f%n", area);

        sc.close();
    }
}