import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Fatura fatura = new Fatura();

        ArrayList<Produto> produtos = new ArrayList<>();
        produtos.add(new Produto("Caneta", 1, 2.50));
        produtos.add(new Produto("Caderno", 2, 25.90));
        produtos.add(new Produto("Mochila", 3, 89.99));

        int opcao = 0;

        while(opcao != 3){
            System.out.println("1 - Comprar");
            System.out.println("2 - Ver Fatura");
            System.out.println("3 - Sair");
            opcao = scanner.nextInt();

            if(opcao == 1){
                System.out.println("Produtos:");
                System.out.println("1 - Caneta - R$ 2.50");
                System.out.println("2 - Caderno - R$ 25.90");
                System.out.println("3 - Mochila - R$ 89.99");

                System.out.println("Digite o codigo do produto:");
                int cod = scanner.nextInt();
                System.out.println("Digite a quantidade:");
                int qtd = scanner.nextInt();

                Produto p = null;
                if(cod == 1){
                    p = produtos.get(0);
                } else if(cod == 2){
                    p = produtos.get(1);
                } else if(cod == 3){
                    p = produtos.get(2);
                }

                if(p != null){
                    fatura.adicionarItem(p, qtd);
                    System.out.println("Adicionado!");
                } else {
                    System.out.println("Produto nao encontrado");
                }

            } else if(opcao == 2){
                fatura.exibirFatura();
            }
        }

        System.out.println("Programa encerrado");
        scanner.close();
    }

}
