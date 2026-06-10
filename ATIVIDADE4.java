package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ATIVIDADE4 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<>();

		int soma = 0;

		for (int i = 0; i < 5; i++) {
			System.out.print("Digite um numero: ");
			numeros.add(ler.nextInt());
		}

		for (int i = 0; i < numeros.size(); i++) {
			soma += numeros.get(i);
		}

		System.out.println("Soma dos numeros: " + soma);
	}

}
