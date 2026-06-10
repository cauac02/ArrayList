package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ATIVIDADE7 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<>();

		boolean todosPositivos = true;

		for (int i = 0; i < 5; i++) {
			System.out.print("Digite um numero: ");
			numeros.add(ler.nextInt());
		}

		for (int i = 0; i < numeros.size(); i++) {
			if (numeros.get(i) < 0) {
				todosPositivos = false;
			}
		}

		if (todosPositivos) {
			System.out.println("Todos os numeros sao positivos.");
		} else {
			System.out.println("Nem todos os numeros sao positivos.");
		}
	}
}
