package fr.dominiquesauvignon.list;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class MyMapsAndStreamsTest {

	public static void main(String[] args) {
		System.out.println("Programme d'exercice de Map avec Stream");
		System.out.println("=======================================");
		
		// 1. Create and initialize the map
		Map<String, Integer> produits = new HashMap<>();
		produits.put("DELL LATITUDE 7480", 10);
		produits.put("EliteBbook x360 G3", 75);
		produits.put("HP Elitebook G4", 20);
		produits.put("Sacoche ordi DELL", 10);
		produits.put("Sacoche ordi HP", 30);
		
		// 2. Display all products
		System.out.println("Affichage du tableau des ventes");
		System.out.println("-------------------------------");
		displayMap(produits);
		
		
		
		// 3a. Products with more than 50 sales
        System.out.println("\nProduits vendus à plus de 50 unités :");
        System.out.println("---------------------------------------");
        produits.entrySet().stream()
        	.filter(entry -> entry.getValue() > 50)
        	.forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));
		
        
        // 3b. Most sold product
        System.out.println("\nProduit le plus vendu :");
        produits.entrySet().stream()
        	.max(Map.Entry.comparingByValue())
        	.ifPresent(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));
        	

        // 3c. Total sales
        System.out.println("\nTotal des ventes :");
        // TODO (Stream + sum)
        //Integer totalDesVentes = produits.entrySet().stream()
        Integer totalDesVentes = produits.values().stream()
        	//.mapToInt(Map.Entry::getValue)
        	.mapToInt(Integer::intValue)
        	.sum();
        System.out.println(totalDesVentes);
		        	
        

        // 3d. Sorted product names by sales desc
        System.out.println("\nProduits triés par ventes décroissantes :");
        // TODO (Stream + sorted + map)
		produits.entrySet().stream()
			.sorted(Map.Entry.<String, Integer> comparingByValue().reversed())
			.forEach(entry -> System.out.println(entry.getKey() + " -> " + entry.getValue()));
	}
	
	
	public static void displayMap(Map <String, Integer> theMap){
		for (Map.Entry<String, Integer> entry : theMap.entrySet()) {
			System.out.println(entry.getKey() + " -> " + entry.getValue());
		}
	}
}