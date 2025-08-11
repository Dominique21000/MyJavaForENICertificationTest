package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MyLoggerTest {

	public static void main(String[] args) {
		Logger log = LogManager.getLogger(MyLoggerTest.class);
		
		log.info("Démarrage de l'application");
		
		List<String> languagesOfDev = new ArrayList<>();
		languagesOfDev.add("vbscript");
		languagesOfDev.add("php");
		languagesOfDev.add("html");
		languagesOfDev.add("Python");
		languagesOfDev.add("Java");
		languagesOfDev.add("PowerShell");
		
		// display of the ArrayList
		displayList(languagesOfDev);
		
		// looking for something
		String entry;
		entry = "j";
		Optional<String> result = languagesOfDev.stream()
				.filter(l -> l.toLowerCase().contains(entry))
				.findFirst();
				
		result.ifPresentOrElse(
				l-> log.info("Language trouvé :-) : " + l),
				() -> log.error("Language non trouvé :-(")
		);
		
		String entry2 = "perle";
		Optional<String> result2 = searchLanguage(languagesOfDev, entry2);
		result2.ifPresentOrElse(
				l-> {
					log.info(entry2);
					log.info("Language trouvé :-)");
					
				},
				() -> log.error("perle Language non trouvé :-(")
		);
		
		log.info("Fin de l'application");
	}
	
	public static void displayList(List<String> languageDeProgrammation) {
		System.out.println("Affichage de la liste");
		System.out.println("=====================");
		System.out.println("Nombre d'éléments de la liste : " + languageDeProgrammation.size());
		System.out.println("Contenu de la liste des langages :");
		for (int i=0; i < languageDeProgrammation.size(); i++) {
			System.out.println(i + " -> " + languageDeProgrammation.get(i));
		}
	}

	private static Optional<String> searchLanguage(List<String> list, String critere) {
	    String critereLower = critere.toLowerCase();
	    return list.stream()
	        .filter(l -> l.toLowerCase().contains(critereLower))
	        .findFirst();
	}
	
}
