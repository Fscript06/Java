import java.util.Scanner;

public class Exemplo01 {
    public static void main(String[] args){
        int idade;
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite sua idade: ");
        idade = ler.nextInt();

        System.out.println("Idade do Usuário: " + idade);
    }

}
