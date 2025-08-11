package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class MyLoggerWithList2Test {

	public static void main(String[] args) {
		Logger log = LogManager.getLogger(MyLoggerTest.class);

        log.info("Démarrage de l'application");
        run(log);
        log.info("Fin de l'application");

	}

	 private static void run(Logger log) {
	        List<String> devLanguages = initializeLanguages();
	        displayList(devLanguages);
	        logSearchResult(devLanguages, "j", log);
	        logSearchResult(devLanguages, "perle", log);
	    }

	 private static List<String> initializeLanguages() {
	        List<String> list = new ArrayList<>();
	        list.add("vbscript");
	        list.add("php");
	        list.add("html");
	        list.add("Python");
	        list.add("Java");
	        list.add("PowerShell");
	        return list;
	    }
	 
	 private static void displayList(List<String> languages) {
	        System.out.println("Affichage de la liste");
	        System.out.println("=====================");
	        System.out.println("Nombre d'éléments dans la liste : " + languages.size());
	        System.out.println("Contenu de la liste des langages :");
	        for (int i = 0; i < languages.size(); i++) {
	            System.out.println(i + " -> " + languages.get(i));
	        }
	    }
	 
	 private static Optional<String> searchLanguage(List<String> languages, String keyword) {
	        String keywordLower = keyword.toLowerCase();
	        return languages.stream()
	                .filter(lang -> lang.toLowerCase().contains(keywordLower))
	                .findFirst();
	}

    private static void logSearchResult(List<String> languages, String keyword, Logger log) {
        Optional<String> result = searchLanguage(languages, keyword);
        result.ifPresentOrElse(
                lang -> log.info("Langage trouvé pour '" + keyword + "' : " + lang),
                () -> log.error("Aucun langage trouvé pour '" + keyword + "' :-(")
        );
    }
}