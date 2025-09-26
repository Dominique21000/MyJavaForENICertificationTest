package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.List;

public class MyArrayList2Test {

	public static void main(String[] args) {
		// initialisation
		List<String> daysOfWeek = new ArrayList<>();
		daysOfWeek.add("Lundi");
		daysOfWeek.add("Mardi");
		daysOfWeek.add("Mercredi");
		daysOfWeek.add("Jeudi");
		daysOfWeek.add("Jeudi");
		daysOfWeek.add("vendredi");
		//daysOfWeek.addFirst("premier ?");
		daysOfWeek.add("Samedi");
		daysOfWeek.add("Dimanche");
		
		
		// begin of the programm
		System.out.println("Début du programme : Jours de la semaine");
		System.out.println("==================");

		// job
		System.out.println("Nombre d'élements de la liste : " + daysOfWeek.size());
		displayList(daysOfWeek);
		
		
		// removeif => supprime si occurence
		// remove => supprime juste la première occurence 
		daysOfWeek.removeIf(e -> e.equals("premier ?"));
		daysOfWeek.removeIf(e -> e.equals("Jeudi"));
		displayList(daysOfWeek);
		
		daysOfWeek.add(3, "Jeudi");
		displayList(daysOfWeek);
		
		// 
		System.out.println("Avec M");
		long numberOfDayBeginByM = daysOfWeek
				.stream()
				.filter(e-> e.contains("M"))
				.count();
		System.out.println("Nombre de jours avec M : " + numberOfDayBeginByM);		
		
				
		daysOfWeek.stream()
			.filter(e -> e.contains("M"))
			.forEachOrdered(data -> System.out.println(data));
				
	}
	
	static public void displayList(List<String> daysOfWeek) {
		System.out.println("Affichage du contenu de la liste");
		System.out.println("--------------------------------");
		for (String elt : daysOfWeek) {
			System.out.println(elt);
		}
	}
}