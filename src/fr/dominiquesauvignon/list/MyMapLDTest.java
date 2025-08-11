package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class MyMapLDTest {

	public static void main(String[] args) {
		// The List
		List<String> langagesDevFrontEnd = new ArrayList<>();
		langagesDevFrontEnd.add("HTML");
		langagesDevFrontEnd.add("CSS");
		
		System.out.println("Affichage de la liste des langages Front-End");
		displayList(langagesDevFrontEnd);
		
		List<String> langagesDevBack = new ArrayList<>();
		langagesDevBack.add("Java");
		langagesDevBack.add("C#");
		langagesDevBack.add("Php");
		
		System.out.println("Affichage de la liste des langages Back-End");
		displayList(langagesDevBack);

		// The Map
		Map<String, List<String>> langages = new HashMap<String, List<String>>();
		langages.put("Front-End", langagesDevFrontEnd);
		langages.put("Back-End", langagesDevBack);
		
		// défi
		// List FullStack
		List<String> langagesFullStack = new ArrayList<String>();
		langagesFullStack.addAll(langagesDevBack);
		langagesFullStack.addAll(langagesDevFrontEnd);
		langages.put("Full-Stack", langagesFullStack);
		
		
		System.out.println("Affichage de la Map");
		System.out.println(("==================="));
		System.out.println("Nombre de catégories : " + langages.size());
		for (Map.Entry<String, List<String>> entry : langages.entrySet()) {
			System.out.println("Catégorie : " + entry.getKey());
			displayList(entry.getValue());
			
			//System.out.println(entry.getKey() +  " - " + entry.getValue() + " - nb éléments " +  entry.getValue().size());			
		}		
		
		
	}
	
	public static void displayList(List<String> liste) {
		System.out.println("Nombre d'élements de la liste : " + liste.size());
		int cpt= 1;
		for (String elt : liste) {
			System.out.println(cpt + " - " +elt.strip());
			cpt=cpt+1;
		}
	}

}
