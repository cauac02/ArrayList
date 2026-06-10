package ArrayList;

import java.util.ArrayList;
import java.util.Scanner;

public class ATIVIDADE5 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		ArrayList<Integer> numeros = new ArrayList<>();

		for (int i = 0; i < 5; i++) {
			System.out.print("Digite um numero: ");
			numeros.add(ler.nextInt());
		}

		System.out.println("Numeros pares:");

		for (int i = 0; i < numeros.size(); i++) {
			if (numeros.get(i) % 2 == 0) {
				System.out.println(numeros.get(i));
			}
		}
	}
}
