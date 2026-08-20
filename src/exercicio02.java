import java.util.Scanner;

public class exercicio02 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int num1 = scanner.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int num2 = scanner.nextInt();

        int soma = num1 + num2;
        int subtracao = num1 - num2;
        int produto = num1 * num2;

        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Produto: " + produto);

        if (num2 != 0) {
            int divisaoInteira = num1 / num2;
            int restoDivisao = num1 % num2;
            System.out.println("Divisão inteira: " + divisaoInteira);
            System.out.println("Resto da divisão: " + restoDivisao);
        } else {
            System.out.println("Não é possível realizar divisão por zero.");
        }

        scanner.close();
    }
}