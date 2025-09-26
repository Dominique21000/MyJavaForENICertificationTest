package fr.dominiquesauvignon.array;

import java.util.Arrays;

public class MyArrayTest {

	public static void main(String[] args) {
		System.out.println("Parcours de tableaux d'entiers");
		System.out.println("==============================");
		
		int [] tabInt = new int[5];
		
		tabInt[0] = 3;
		tabInt[1] = 0;
		tabInt[2] = 2;
		tabInt[3] = 5;
		tabInt[4] = 7;
		
		System.out.println("Parcours du tableau initial");
		/*
		for (int i = 0 ; i< tabInt.length ; i++) {
			System.out.println(i + " -> " + tabInt[i]);
		}
		*/
		displayArrayInt(tabInt);
		
		Arrays.sort(tabInt);
		System.out.println("Après tri :");
		displayArrayInt(tabInt);		
	}
	
	
	static void displayArrayInt(int[] entry)
	{
		for (int i=0; i< entry.length; i++) {
			System.out.println(i + " -> " + entry[i] );
		}
	}
	
}