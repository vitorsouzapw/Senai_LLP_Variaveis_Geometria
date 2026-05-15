import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double comprimento, largura, altura, area;

        System.out.println("Digite o comprimento:");
        comprimento = sc.nextDouble();

        System.out.println("Digite a largura:");
        largura = sc.nextDouble();

        System.out.println("Digite a altura:");
        altura = sc.nextDouble();

        area = 2 * (
                (comprimento * largura) +
                (comprimento * altura) +
                (largura * altura)
        );

        System.out.printf("A área total da caixa é: %.2f%n", area);

        sc.close();
    }
}
