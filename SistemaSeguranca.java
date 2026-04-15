import java.util.Scanner;

public class SistemaSeguranca {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- SISTEMA DE DETECÇÃO DE INTRUSOS ---");

        // 1. Pergunta a quantidade de andares
        System.out.print("Digite o número de andares do prédio: ");
        int totalAndares = leitor.nextInt();

        // Loop para percorrer cada andar
        for (int i = 1; i <= totalAndares; i++) {
            System.out.println("\n--- Configurando Andar " + i + " ---");
            
            System.out.print("Quantos sensores existem neste andar? ");
            int totalSensores = leitor.nextInt();

            // Loop para verificar cada sensor do andar atual
            for (int j = 1; j <= totalSensores; j++) {
                System.out.print("O sensor " + j + " detectou movimento? (digite 'true' para sim ou 'false' para não): ");
                boolean movimento = leitor.nextBoolean();

                // Se houver movimento, o alerta é emitido
                if (movimento) {
                    System.out.println("!!! ALERTA DE INTRUSO: Movimento no Andar " + i + ", Sensor " + j + " !!!");
                } else {
                    System.out.println("Sensor " + j + " operando normalmente (Vazio).");
                }
            }
        }

        System.out.println("\n--- Varredura finalizada. Sistema em monitoramento. ---");
        leitor.close();
    }
}