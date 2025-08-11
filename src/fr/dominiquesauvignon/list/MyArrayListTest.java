package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.Iterator;

public class MyArrayListTest {

	public static void main(String[] args) {
		ArrayList<String> al_ld = new ArrayList<>();

		al_ld.add("Php");
		al_ld.add("Javadsfdg");
		al_ld.add("C#");
		al_ld.add("perle");
		al_ld.add("à supprimer");
		
		// display of the list
		displayList(al_ld);
		
		// modif
		al_ld.set(1, "Java");
		
		// display of the list
		System.out.println("Affichage de la liste");
		System.out.println("Nombre d'éléments de la liste : " + al_ld.size());
		System.out.println("=====================");
		for (int i=0; i < al_ld.size(); i++) {
			System.out.println(i + " -> " + al_ld.get(i));
		}
		
		// suppression d'un élement par la valeur via un Iterator
		Iterator<String> it = al_ld.iterator();
		while (it.hasNext()) {
			if (it.next().equals("perle")) {
				it.remove();
			}
		}
		
		al_ld.remove("à supprimer");
		
		
		
		// display of the list
		displayList(al_ld);
	}
	
	public static void displayList(ArrayList<String> list) {
		System.out.println("Affichage de la liste");
		System.out.println("=====================");
		System.out.println("Nombre d'éléments de la liste : " + list.size());
		for (int i=0; i < list.size(); i++) {
			System.out.println(i + " -> " + list.get(i));
		}
	}
}
