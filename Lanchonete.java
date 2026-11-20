import java.util.Scanner;
public class Lanchonete{

    static final double VALOR_1 = 30.0;
    static final double VALOR_2 = 60.0;
    static final double VALOR_3 = 100.0;
    static final double DESCONTO_1 = 0.05;
    static final double DESCONTO_2 = 0.10;
    static final double DESCONTO_3 = 0.15;
    static final int MAX_ITENS_CARRINHO = 20;
    static final int CODIGO_FINALIZAR = 0;

    static int[] codigos = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

    static String[] nomes = {
        "X-Burguer",
        "X-Salada",
        "X-Bacon",
        "Cachorro-Quente",
        "Batata Frita",
        "Coxinha de Frango",
        "Refrigerante Lata (350ml)",
        "Suco Natural (350ml)",
        "Agua Mineral (500ml)",
        "Milkshake (400ml)"
    };

    static double[] precos = {15.00, 18.00, 22.00, 12.00, 10.00, 7.00, 6.00, 8.00, 4.00, 16.00};

    static String[] categorias = {
        "Lanche", "Lanche", "Lanche", "Lanche", "Lanche", "Lanche",
        "Bebida", "Bebida", "Bebida", "Bebida"
    };

    static int[][] carrinho = new int[MAX_ITENS_CARRINHO][2];
    static double[] subtotais = new double[MAX_ITENS_CARRINHO];
    static int qtdItensCarrinho = 0;

    public static void main(String[] args) {
        System.out.println("cardapio da lanchonete");
        System.out.printf("%-35s %s%n", "Lanches", "Preços");
        mostrarCardapio();
    }

    static void mostrarCardapio() {
        for (int i = 0; i < nomes.length; i++) {
            System.out.printf("%2d - %-30s R$ %6.2f%n",codigos[i], nomes[i], precos[i]);
        }
    }
}