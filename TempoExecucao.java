import java.util.Arrays;
import java.util.Random;

public class TempoExecucao {
    public static void main(String[] args) {
        int tamanho = 1000000;
        int[] dados = new int[tamanho];
        Random random = new Random();

        for (int i=0;i<tamanho;i++)dados[i]=i;

        System.out.println("Comparando buscas (10 rodadas) - Alvo: Aleatório\n");
        System.out.printf("%-10s | %20s | %-20s%n","Rodada","Linear (ns)","Binária(ns)");
        System.out.println("-----------------------------------------------------------------------------");

        for (int i=1; i<=10;i++){
            int alvo = random.nextInt(tamanho);

            long inicioLinear = System.nanoTime();
            buscaLinear(dados,alvo);
            long fimLinear = System.nanoTime();

            long inicioBinaria = System.nanoTime();
            buscaBinaria = System.nanoTime();
            long fimBinaria = System.nanoTime();
        }
    }
}
