import java.util.InputMismatchException;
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
    static double valorTotal = 0;

    public static void main(String[] args) {
        System.out.println("cardapio da lanchonete");
        System.out.printf("%-35s %s%n", "Lanches", "Preços");
        mostrarCardapio();
        escolherPedido();
        calcularSubtotal();
    }

    // mostra todo o cardapio do sistema, lendo linha por linha, cada matriz
    static void mostrarCardapio() {
        for (int i = 0; i < nomes.length; i++) {
            System.out.printf("%2d - %-30s R$ %6.2f%n",codigos[i], nomes[i], precos[i]);
        }
        System.out.println("[0] para terminar o pedido");
    }

    static void escolherPedido() {
        Scanner Scan = new Scanner(System.in);

        while (true) {
            try { // entrada 0, o estagio de escolher acaba.
                System.out.println("-".repeat(45));
                System.out.print("escolha seu lanche: ");
                int entrada = Scan.nextInt();

                if (entrada == 0) {
                    break;
                }

                if (entrada < 1 || entrada > 10) { //valida se a entrada foi de 1 a 10, voltando a perguntar o pedido.
                    System.out.println("nosso cardapio apresenta apenas 10 opções");
                    continue;
                }

                System.out.print("quantidade: ");
                int quantidade = Scan.nextInt();

                if (quantidade < 0) {
                    System.out.println("essa quantidade não pode ser registrada!");
                    continue;
                }

                //vai verificar se não tem esse item na matriz, caso tenha, ele adiciona no pedido anterior o valor
                boolean itemExistente = false;

                for (int i = 0; i < qtdItensCarrinho; i++) {
                    if (carrinho[i][0] == entrada) {
                        carrinho[i][1] += quantidade;
                        itemExistente = true;
                        System.out.println("Quantidade atualizada! Total desse item: " + carrinho[i][1]);
                        break;
                    }
                }
                
                if (!itemExistente) {
                carrinho[qtdItensCarrinho][0] = entrada;
                carrinho[qtdItensCarrinho][1] = quantidade;
                qtdItensCarrinho++;
                System.out.println("adicionado ao pedido!");
                } 
            }
            catch (InputMismatchException e) { //alerta de erro, caso o usuário escreva algo de errado.
                System.out.println("Error! Tente alguma opção dentro do cardapio");
                Scan.nextLine();
            }
        }
    }

    static void calcularSubtotal() { //faz o calculo do valor total do pedido.
        for (int i = 0; i < qtdItensCarrinho; i++) {
            valorTotal += carrinho[i][1] * precos[carrinho[i][0] - 1];
        }
    }
}