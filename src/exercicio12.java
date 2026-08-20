import java.util.Locale;
import java.util.Scanner;

public class exercicio12 {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o consumo de energia em kWh: ");
        double consumo = scanner.nextDouble();

        double tarifa;

        if (consumo <= 100) {
            tarifa = 0.50;
        } else if (consumo <= 300) {
            tarifa = 0.75;
        } else {
            tarifa = 1.10;
        }

        double valorConta = consumo * tarifa;

        System.out.printf("Tarifa aplicada: R$ %.2f por kWh%n", tarifa);
        System.out.printf("Valor total da conta: R$ %.2f%n", valorConta);

        scanner.close();
    }
}
