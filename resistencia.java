import java.util.Scanner;

public class resistencia {
    public static void main(String[] args){
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite o valor do R1: ");
        int num1 = ler.nextInt();

        System.out.println("Digite o valor do R2: ");
        int num2 = ler.nextInt();

        System.out.println("Digite o valor do R3: ");
        int num3 = ler.nextInt();

        System.out.println("Digite o valor do R4");
        int num4 = ler.nextInt();

        int resultado = num1 + num2 + num3 + num4;

        System.out.println("A soma dá: " + resultado);

        ler.close();


    }

}
