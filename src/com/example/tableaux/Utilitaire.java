package com.example.tableaux;

public class Utilitaire {

	public static void affiche(double t[][]) {
		for (int i = 0; i < t.length; i++) {
			for (int j = 0; j < t[i].length; j++) {
				System.out.println(t[i][j] + "");
			}
			System.out.println();
		}
	}

	public static boolean regulier(double t[][]) {
		if (t.length == 0)
			return true;

		int taille = t[0].length;

		for (int i = 1; i < t.length; i++) {
			if (t[i].length != taille) {
				return false;
			}
		}
		return true;
	}

	public static double[] sommeLignes(double t[][]) {
		double[] somme = new double[t.length];
		for (int i = 0; i < t.length; i++) {
			double s = 0;
			for (int j = 0; j < t[i].length; j++) {
				s += t[i][j];
			}
			somme[i] = s;
		}
		return somme;
	}

	public static double[][] somme(double[][] t1, double[][] t2) {
		if (!regulier(t1) || !regulier(t2)) {
			return null;
		}
		if (t1.length != t2.length || t1[0].length != t2[0].length) {
			return null;
		}

		int ligne = t1.length;
		int colonne = t1[0].length;

		double[][] r = new double[ligne][colonne];

		for (int i = 0; i < ligne; i++) {
			for (int j = 0; j < colonne; j++) {
				r[i][j] = t1[i][j] + t2[i][j];
			}
		}
		return r;

	}

}
