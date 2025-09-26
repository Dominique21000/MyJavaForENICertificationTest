package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class MyArrayListAdvancedTest {

	public static void main(String[] args) {
		List<String> fruits = new ArrayList<>();
		fruits.add("Tomate");
		fruits.add("Pomme");
		fruits.add("Bananes");
		fruits.add("Poire");
		
		System.out.println("\nTous fruits");
		// listes des fruits
		for (String elt : fruits) {
			System.out.println(elt);
		}
		System.out.println("-------");
		
		System.out.println("\nFruits commençant par un P : ");
		// liste triés des fruits commençant par un P
		fruits.stream()
			.sorted()
			.filter(d -> d.startsWith("P"))
			.forEach(System.out::println);
		
		System.out.println("\nLes fruits dans l'ordre inverse");
		// les fruits dans l'ordre inverses
		fruits.stream()
			.sorted(Comparator.reverseOrder())
			.forEach(System.out::println);
	}
}