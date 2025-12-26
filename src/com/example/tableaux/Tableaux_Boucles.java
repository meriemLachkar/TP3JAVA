package com.example.tableaux;

import java.util.Arrays;
import java.util.Scanner;

public class Tableaux_Boucles {

	public static void main(String args[]) {

		// Exercise 1
		/*
		 * Écrire un programme calculant la somme des n premiers termes de la série
		 * harmonique : 1 + 1/2 + 1/3 + 1/4 + … + 1/n. La valeur de n sera lue en
		 * donnée.
		 */

		Scanner in = new Scanner(System.in);
		// System.out.print("Entrer un nombre n : ");
		// int n = in.nextInt();

		// System.out.print("1");
		// for (int i = 1; i < n; i++) {
		// System.out.print(" + 1/" + (i + 1));
		// }

		// Exercise 2
		/*
		 * Écrire un programme qui affiche un triangle isocèle formé d’étoiles. La
		 * hauteur du triangle (son nombre de lignes) sera fournie en donnée, comme dans
		 * l’exemple ci-dessous.
		 * 
		 * On s’arrangera pour que la dernière ligne du triangle s’affiche sur le bord
		 * gauche de l’écran.
		 */

		// int ligne = 4;
		// for (int i = 0; i < ligne; i++) {
		// for (int j = ligne - i; j >= 1; j--)
		// System.out.print(" ");
		// for (int j = 0; j <= i; j++)
		// System.out.print("* ");
		// System.out.println();
		// System.out.println();
		// }

		// Exercise 3

		/*
		 * System.out.println("Combien de valeurs ? "); int nombre = in.nextInt(); int[]
		 * tableau = new int[nombre];
		 * 
		 * for (int i = 0; i < nombre; i++) { int nImpair = 2 * i + 1; tableau[i] =
		 * nImpair * nImpair; }
		 * 
		 * for (int i = 0; i < nombre; i++) { int nImpair = 2 * i + 1;
		 * System.out.println(nImpair + " a pour carré " + tableau[i]); } in.close();
		 */
	}

}
