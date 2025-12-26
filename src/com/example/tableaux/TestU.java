package com.example.tableaux;

public class TestU {

	public static void main(String[] args) {
		double t1[][] = { { 55, 66, 77 }, { 88, 99, 10 } };
		double t2[][] = { { 11, 22, 33 }, { 44, 45, 46 } };

		System.out.println("Affichage de t1 : ");
		Utilitaire.affiche(t1);

		System.out.println("Tableau regulier ? " + Utilitaire.regulier(t1));

		System.out.println("Somme de lignes de t1 : ");

		double sommes[] = Utilitaire.sommeLignes(t1);
		for (double s : sommes) {
			System.out.println(s);
		}

		System.out.println("Somme de t1 et t2 : ");
		double somme[][] = Utilitaire.somme(t1, t2);

		if (somme != null) {
			Utilitaire.affiche(somme);
		} else {
			System.out.println("Les tableaux ne sont pas compatibles");
		}
	}
}
