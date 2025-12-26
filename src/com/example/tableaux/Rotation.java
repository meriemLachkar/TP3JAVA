package com.example.tableaux;

import java.util.Scanner;

public class Rotation {

	public static void rotate90ClockwiseInPlace(int[][] A) {

		int n = A.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				int save = A[i][j];
				A[i][j] = A[j][i];
				A[j][i] = save;
			}
		}

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n / 2; j++) {
				int save = A[i][j];
				A[i][j] = A[i][n - 1 - j];
				A[i][n - 1 - j] = save;

			}
		}
	}

	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);
		System.out.println("combien de lignes? ");
		int n = in.nextInt();
		int A[][] = new int[n][n];

		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				A[i][j] = in.nextInt();
			}
		}
		
		rotate90ClockwiseInPlace(A);
		
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < n; j++) {
				System.out.print(A[i][j] + " ");
			}
			System.out.println();
		}
		in.close();
	}

}
