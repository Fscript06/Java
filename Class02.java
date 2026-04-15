import java.util.Scanner;

public class Class02 {
    public static void main (String[] args){
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite a produção dos produtos agrícolas: ");
        int agrícolas = ler.nextInt();

        System.out.println("Digite a produção dos produtos florestais: ");
        int florestais = ler.nextInt();

        System.out.println("Digite a produção dos produtos pesqueiros: ");
        int pesqueiros = ler.nextInt();

        float media = (agrícolas+florestais+pesqueiros)/3;

        System.out.println("A média total da produção dos recursos: "+media);

        ler.close();
    }

}
