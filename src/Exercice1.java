import java.util.Scanner;

public class Exercice1 {

	public static void executer(Scanner scanner) {
		System.out.println("=== Exercice 1 : Itérations et tableaux ===");

		// 1. Saisir un entier strictement positif n
		int n;
		do {
			System.out.print("Entrez un entier strictement positif n : ");
			n = scanner.nextInt();
		} while (n <= 0);

		// 2. Remplir un tableau T de taille n
		int[] T = new int[n];
		for (int i = 0; i < n; i++) {
			System.out.print("T[" + i + "] = ");
			T[i] = scanner.nextInt();
		}

		// 3. Saisir m puis trouver première et dernière occurrence
		System.out.print("Entrez l'entier m à rechercher : ");
		int m = scanner.nextInt();

		int premiere = -1;
		int derniere = -1;
		for (int i = 0; i < n; i++) {
			if (T[i] == m) {
				if (premiere == -1) {
					premiere = i;
				}
				derniere = i;
			}
		}

		if (premiere == -1) {
			System.out.println("La valeur " + m + " n'est pas présente dans T.");
		} else {
			System.out.println("Première occurrence de " + m + " : indice " + premiere);
			System.out.println("Dernière occurrence de " + m + " : indice " + derniere);
		}

		// 4. Vérifier que tous les éléments de T sont distincts
		boolean tousDistincts = true;
		for (int i = 0; i < n && tousDistincts; i++) {
			for (int j = i + 1; j < n; j++) {
				if (T[i] == T[j]) {
					tousDistincts = false;
					break;
				}
			}
		}

		System.out.println("Tous les éléments de T sont distincts : " + tousDistincts);
	}
}
