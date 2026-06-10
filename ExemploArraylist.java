package ArrayList;

import java.util.ArrayList;

public class ExemploArraylist {
	public static void main(String[] args) {

		// Criando um ArrayList de números inteiros
		ArrayList<Long> numeros = new ArrayList<>();

		// Adicionando elementos
		numeros.add(10l);
		numeros.add(20l);

		// Acessando elementos do ArrayList
		System.out.println(numeros.get(0)); // Saída: 10
		System.out.println(numeros.get(1)); // Saída: 20

		// Modificando um elemento do ArrayList
		numeros.set(1, 25l);
		System.out.println(numeros.get(1)); // Saída: 25

		// Removendo um elemento do ArrayList
		numeros.remove(0);
		System.out.println(numeros.get(0)); // Saída: 25

		// Obtendo o tamanho do ArrayList
		System.out.println(numeros.size()); // Saída: 1

	}
}
