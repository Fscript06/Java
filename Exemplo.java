public class Exemplo{
    final int valor = 10;

    static final int Valor_Global = 20;

    public static void main(String[] args) {
        Exemplo obj1 =  new Exemplo();
        Exemplo obj2 =  new Exemplo();

        System.out.println(obj1.valor);
        System.out.println(obj2.valor);

        System.out.println(Exemplo.Valor_Global);
        System.out.println(Valor_Global);
    }
}