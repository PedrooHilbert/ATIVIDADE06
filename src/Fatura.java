import java.util.ArrayList;

public class Fatura {

    private ArrayList<Item> itens;
    private double valorTotal;

    public Fatura(){
        itens = new ArrayList<>();
        valorTotal = 0;
    }

    public void adicionarItem(Produto produto, int quantidade){
        Item item = new Item(produto, quantidade);
        itens.add(item);
        valorTotal = valorTotal + item.getValorTotal();
    }

    public void exibirFatura(){
        for(int i = 0; i < itens.size(); i++){
            System.out.println("Produto: " + itens.get(i).getProduto().getNome());
            System.out.println("Quantidade: " + itens.get(i).getQuantidade());
            System.out.println("Valor total do item: " + itens.get(i).getValorTotal());
            System.out.println("---");
        }
        System.out.println("Valor total: " + valorTotal);
    }

    public ArrayList<Item> getItens(){
        return itens;
    }

    public double getValorTotal(){
        return valorTotal;
    }

}
