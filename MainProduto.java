package produtos;

public class MainProduto {

	public static void main(String[] args) {
		Produto p1 = new Produto();
		Produto p2 = new Produto();
		Produto p3 = new Produto();
		
		p1.adicionar();
		p1.exibir();
		p1.remover();
		p1.exibir();
		
		p2.adicionar();
		p2.exibir();
		p2.remover();
		p2.exibir();
		
		p3.adicionar();
		p3.exibir();
		p3.remover();
		p3.exibir();

	}

}
