import java.util.Scanner;


public class Class03 {
    public static void main (String[] args){
        Scanner ler = new Scanner (System.in);

        String [] dias = {"Segunda, Terça, Quarta, Quinta, Sexta, Sábado, Domingo"};
        double [] valoresPeso = new double[7];

        double soma = 0;

        for (int i = 0; i < dias.length; i ++){
            System.out.println("Digite o peso de " +dias[i]+ ":");
            valoresPeso[i] = ler.nextDouble();

            soma += valoresPeso[i];


        }
        double media = soma / dias.length;

        System.out.println("\n--- Resultados ---");
        System.out.printf("A soma total é: %.2f kg\n", soma);
        System.out.printf("A média de peso da semana foi: %.2f kg\n", media);
        
        ler.close();
    }


}
