package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.List;

public class MyExoListAvecCommTest {

	public static void main(String[] args) {
		/**
		* "Écrivez une méthode public static List<String> filtrerMotsLongs(List<String> mots, int longueurMin) qui 
		* retourne une nouvelle liste contenant uniquement les mots dont la longueur est supérieure ou égale à longueurMin."
		* Contraintes :
		* Utiliser un Stream.
		* Ne pas modifier la liste d’origine.
		 */
		
		int longueurMin = 5;

		// 1 creation de la liste
		List<String> myList = new ArrayList<>();
		
		// 2 ajout des élements
		myList.add("Victor");
		myList.add("Totor");
		myList.add("Maison");
		myList.add("conjugaison");
		myList.add("anti-constitutionnellement");
		myList.add("elle");
		
		// 3. le stream
		List<String> listGrand = myList.stream()
				.filter( s -> s.length() > longueurMin)
				.toList();
			
		
		// 4. affichage de la liste 
		for(String elt : listGrand) {
			System.out.println(elt.toString());
		}
		
	}

}
