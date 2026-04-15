import java.util.Scanner;

public class repeticao {
    public static void main(String[] args){
        Scanner ler = new Scanner (System.in);
        int r1, r2, r3;
        double resultado;

        System.out.println("Digite o valor do R1: ");
        r1 = ler.nextInt();

        System.out.println("Digite o valor do R2: ");
        r2 = ler.nextInt();

        System.out.println("Digite o valor do R3:");
        r3 = ler.nextInt();

        System.out.println("O circuito está em série ou em paralelo (Digite 1 se for em série ou se for paralelo digite 2) ");
        int opcao = ler.nextInt();

        if (opcao == 1){
             resultado = r1 + r2 + r3;
             System.out.println("Resistência de "+ resultado +"Ohms.");


        } else if (opcao == 2){
             resultado = (1/r1) + (1/r2)+ (1/r3);
             System.out.println("Resistência de "+ resultado +"Ohms.");

        } else {
            System.out.println("Opção inválida!");
        }


    }

}
