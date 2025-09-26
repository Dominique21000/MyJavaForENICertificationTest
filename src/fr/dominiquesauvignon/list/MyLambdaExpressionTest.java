package fr.dominiquesauvignon.list;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;

public class MyLambdaExpressionTest {

	public static void main(String[] args) {
		System.out.println("Application : entrainement aux expressions lambda");
		System.out.println("=================================================");
		
		List<String> names = Arrays.asList("Alice", "Bob", "Anna", "Alex", "Charlie");
		displayList(names);

		// Afficher la liste avec index via Stream
		//System.out.println("\nLa liste avec indices via Stream : ");
        /*IntStream.range(0, names.size())
                 .forEach(i -> System.out.println(i + " -> " + names.get(i)));
                 */
        
		// Afficher uniquement les noms commençant par "A" avec leur index
		System.out.println("\nLa liste commençant par 'A' avec indices via Stream : ");
        IntStream.range(0, names.size())
        	.filter(i -> names.get(i).startsWith("A"))
        	.mapToObj(i -> i + " -> " + names.get(i).toUpperCase())
        	.forEach(System.out::println);


		
		System.out.println("\nNoms commençant par A : ");
		names.stream()
			.filter(name -> name.startsWith("A"))
			.map(String::toUpperCase)
			.forEach(System.out::println);
		

	}
	
	static public void displayList(List<String> l) {
		/*for(String elt : l) {
			System.out.println(l.indexOf(elt) + " -> " + elt);
		}*/
		for (int i = 0; i < l.size(); i++) {
	        System.out.println(i + " -> " + l.get(i));
	    }
	}

}
