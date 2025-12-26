package com.example.tableaux;

import java.util.Scanner;

public class FenetreGlissante {
	public static void main(String[] args) {
		Scanner in = new Scanner(System.in);

		int n = in.nextInt();
		int k = in.nextInt();

		int T[] = new int[n];

		for (int i = 0; i < n; i++)
			T[i] = in.nextInt();

		int max = 100000;

		int freq[] = new int[max + 1];

		int distinct = 0;

		for (int i = 0; i < k; i++) {
			if (freq[T[i]] == 0)
				distinct++;
			freq[T[i]]++;
		}
		System.out.print(distinct + " ");

		for (int i = k; i < n; i++) {
			int outside = T[i - k];
			freq[outside]--;
			if (freq[outside] == 0)
				distinct--;

			int inside = T[i];
			if (freq[inside] == 0)
				distinct++;
			freq[inside]++;

			System.out.println(distinct + "");

		}

	}

}
