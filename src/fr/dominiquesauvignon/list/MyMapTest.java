package fr.dominiquesauvignon.list;

import java.awt.DisplayMode;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;

public class MyMapTest {

	public static void main(String[] args) {
		// initialisation
		Map<Integer, String> languageDevMap = new HashMap<>();
		
		// filling the map 
		languageDevMap.put(1, "Java");
		languageDevMap.put(2, "Php");
		languageDevMap.put(3, "TypeScriptfdgdfgd");
		languageDevMap.put(4, "ah que Perle");
		
		displayMyMap(languageDevMap);
		
		// Modifying of a element
		languageDevMap.replace(3, "TypeScript");
		
		displayMyMap(languageDevMap);
		
		// removing of an element
		languageDevMap.remove(4);
	
		System.out.println("Au final => ");
		displayMyMap(languageDevMap);
		
		// searching for an element
		System.out.println("Java est-il dans la liste : " +
				languageDevMap.values().stream()
				.anyMatch( val -> val.toLowerCase().contains("java"))
				);
		
		System.out.println("Java est dedans ? " +
		languageDevMap.containsValue("Java"));
		
		
		// new Map
		Map<String, String> frameworks = new HashMap<>();
		frameworks.put("Php", "Symphony");
		frameworks.put("Java","Spring Boot");
		frameworks.put("Python", "Django");
		frameworks.put("Javascript", "Anguler");
		
		System.out.println("Afficage de Frameworks");
		displayMyMap(frameworks);
		
		// add of an element
		frameworks.put("Javascript","Vue.js" );
		// test : replace after insert
		frameworks.replace("Javascript", "Angular");
		
		// sorting the Map framework map
		Map<String, String> sortedMapOfFrameworks =
				frameworks.entrySet().stream()
					.sorted(Map.Entry.comparingByKey())
					.collect(Collectors.toMap(
							Map.Entry::getKey,
							Map.Entry::getValue,
							(v1, v2) -> v1,
							LinkedHashMap::new));
		
		displayMyMap(sortedMapOfFrameworks);
		
		
	}
	
	/*
	public static void displayMyMap(Map<Integer, String> myMap) {
		System.out.println("Affichage de la liste");
		System.out.println("=====================");
		System.out.println("Nombre de couple (clé / valeurs) de la liste : " + myMap.size());
		for (Map.Entry<Integer, String> entry : myMap.entrySet()) {
			System.out.println(entry.getKey() + " - " + entry.getValue());
		}
	}*/
	
	public static <K, V> void displayMyMap(Map<K, V> myMap) {
		System.out.println("Affichage de la liste");
		System.out.println("=====================");
		System.out.println("Nombre de couple (clé / valeurs) de la liste : " + myMap.size());
		for (Entry<K, V> entry : myMap.entrySet()) {
			System.out.println(entry.getKey() + " - " + entry.getValue());
		}
	}

	public static Map<String, String> addAndSortByKey(
	        Map<String, String> originalMap,
	        String newKey,
	        String newValue
	) {
	    // Crée une nouvelle map de travail avec les éléments existants
	    Map<String, String> updatedMap = new HashMap<>(originalMap);

	    // Ajoute ou met à jour l'entrée
	    updatedMap.put(newKey, newValue);

	    // Retourne une version triée par clé, avec ordre conservé
	    return updatedMap.entrySet().stream()
	            .sorted(Map.Entry.comparingByKey())
	            .collect(Collectors.toMap(
	                    Map.Entry::getKey,
	                    Map.Entry::getValue,
	                    (v1, v2) -> v1,
	                    LinkedHashMap::new
	            ));
	}
}
