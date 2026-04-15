import java.util.Scanner;

public class Soma {
    public static void main(String[] args) {
        // Cria um scanner para ler a entrada do teclado
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        int num1 = leitor.nextInt();

        System.out.print("Digite o segundo número: ");
        int num2 = leitor.nextInt();

        // Realiza a soma
        int resultado = num1 + num2;

        // Exibe o resultado
        System.out.println("A soma de " + num1 + " + " + num2 + " é: " + resultado);

        leitor.close();
    }
}
