import java.util.Random;
import java.util.Scanner;

public class Main01 {
    public static void main(String [] args){
        Scanner ler = new Scanner (System.in);
        Random dado = new Random();

        int posicaoAtual = 1;
        int objetivo = 20;

        System.out.println("---Início do Jogo---");
        System.out.println("Você está na casa: "+ posicaoAtual);

        while (posicaoAtual < objetivo){
            System.out.println("\nPressione ENTER pra lançar o dado...");
            ler.nextLine();

            int valorDado = dado.nextInt(6)+1;
            System.out.println("O dado caiu em: "+valorDado);

            posicaoAtual += valorDado;

            if (posicaoAtual >= objetivo){
                System.out.println("Você avançou "+valorDado+" casas.");
                System.out.println("Parabéns! Você alcançou a casa "+posicaoAtual+" e venceu o jogo!");

            }else{
                System.out.println("Você avançou "+valorDado+" casas.");
                System.out.println("Sua posição atual é: "+posicaoAtual);
            }

        }


    }

}
