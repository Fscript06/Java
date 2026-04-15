import java.util.Scanner;

public class Class01 {
    public static void main (String[] args){
        Scanner ler = new Scanner(System.in);

        System.out.println("Digite o seu peso em kg: ");
        int peso = ler.nextInt();

        System.out.println("Digite a sua altura em metros: ");
        float altura = ler.nextFloat();

        double imc = peso / (altura*altura);

        if (imc < 18.5){
            System.out.println("Abaixo do peso!");
        } else if (imc >= 18.5 && imc <25  ){
            System.out.println("Peso normal!");
        } else if (imc>=25 && imc < 30){
            System.out.println("Sobrepeso!");
        } else {
            System.out.println("Obeso!");
        }

        

    }

}
