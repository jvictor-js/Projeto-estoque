package produtos;

import java.util.Scanner;

public class Produto {
	String nome;
	double preco;
	int quantidade;
	
	Scanner sc = new Scanner(System.in);
	Scanner scNum = new Scanner(System.in);
	Scanner scDob = new Scanner(System.in);
	
	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public double getPreco() {
		return preco;
	}
	public void setPreco(double preco) {
		this.preco = preco;
	}
	public int getQuantidade() {
		return quantidade;
	}
	public void setQuantidade(int quantidade) {
		this.quantidade = quantidade;
	}
	
	public void adicionar() {
		System.out.println("--- Adicionando produtos ---");
		System.out.println("Digite o nome do produto que deseja adicionar: ");
		nome = sc.nextLine();
		System.out.println("Informe qual o preço do produto: ");
		preco = scDob.nextDouble();
		System.out.println("Quantas unidades deseja adicionar? ");
		quantidade = scNum.nextInt();
	}
	
	public void remover() {
		System.out.println("--- Removendo produtos ---");
		System.out.println("Deseja remover algum produto? (S/N)");
		char escolha = sc.nextLine().toUpperCase().charAt(0);
		if (escolha == 'S') {
			String nomeRemover;
			int unidadeRemovidas;
			System.out.println("Informe o nome do produto que deseja remover: ");
			nomeRemover = sc.nextLine();
			if (nomeRemover.equalsIgnoreCase(nome)) {
				System.out.println("Quantas unidades deseja remover? ");
				unidadeRemovidas = scNum.nextInt();
				if (unidadeRemovidas < 0) {
					System.out.println("Quantidade inválida!");
				} else {
					if (unidadeRemovidas <= quantidade) {
						quantidade -= unidadeRemovidas;
					} else {
						System.out.println("Você está tentando remover um número que é maior que a quantidade disponível!");
					}
				}
				
			} else {
				System.out.println("Não existe nenhum produto com esse nome no estoque.");
			}
			
			
		} else if (escolha == 'N'){
			System.out.println("Está bem, obrigado!");
		} else {
			System.out.println("Escolha inválida!");
		}
		
	}
	
	public void exibir() {
		System.out.println("--- Produtos ---");
		System.out.println("Nome: " + nome);
		System.out.println("Preço: " + preco);
		System.out.println("Quantidade: " + quantidade);
	}
	
	
}
