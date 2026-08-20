import java.util.Locale;
import java.util.Scanner;

public class exercicio03 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o valor em reais (R$): ");
        double valorReais = scanner.nextDouble();

        System.out.print("Digite a cotação atual do dólar (US$): ");
        double cotacaoDolar = scanner.nextDouble();

        double valorConvertido = valorReais / cotacaoDolar;

        System.out.printf("R$ %.2f equivalem a US$ %.2f%n", valorReais, valorConvertido);

        scanner.close();
    }
}