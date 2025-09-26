package fr.dominiquesauvignon.simple;

import java.util.Arrays;
import java.util.stream.IntStream;

public class SuiteChiffre {

	public static void main(String[] args) {
		System.out.println("SuiteChiffre");

		System.out.println(args.length);
		
		calculMoyenne(4,7,52,36,35,18);
	}
	
	public static void calculMoyenne(int... tabNum) {
		if(tabNum.length==0 ) {
			System.out.println("Pas de chiffre");
		}
		else {
			System.out.println(tabNum.length);
			IntStream streamOfEntier = Arrays.stream(tabNum);
			System.out.println("Somme :" + streamOfEntier
					.sum()
					);
			
			IntStream streamOfEntier2 = Arrays.stream(tabNum);
			double moy = streamOfEntier2
							.average()
							.getAsDouble();
							
			System.out.println(moy);
		}							
	}
}