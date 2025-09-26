package fr.dominiquesauvignon.simple;

public class SimpleExoTest {

	public static void main(String[] args) {
		System.out.println("Affichage des paramètres");
		for (String elt : args) {
			System.out.println(elt.toString());
		}
		System.out.println("-------");
		
		System.out.println("arg 1 : " + args[1]);
	}
	
	

}
