package fr.dominiquesauvignon.files;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class MyCopyOfFileTest {
	public static void main(String[] args) {
	    String source = "fichierOrigine.txt";
	    String destination = "fichierDestination.txt";
	
	    try {
	        copierFichier(source, destination);
	        System.out.println("Copie réussie !");
	    } catch (IOException e) {
	        System.err.println("Erreur lors de la copie : " + e.getMessage());
	        }
	    }
	
 	/**
	 * Copie un fichier source vers une destination en utilisant des flux.
	 *
	 * @param sourcePath      Chemin du fichier source
	 * @param destinationPath Chemin du fichier de destination
	 * @throws IOException si une erreur survient lors de la copie
	 */
	public static void copierFichier(String sourcePath, String destinationPath) throws IOException {
	    // try-with-resources : assure la fermeture automatique des flux
	    try (FileInputStream fis = new FileInputStream(sourcePath);
	         FileOutputStream fos = new FileOutputStream(destinationPath)) {
	
	        byte[] buffer = new byte[8192]; // buffer de 8 Ko
	        int longueur;
	        while ((longueur = fis.read(buffer)) != -1) {
	            fos.write(buffer, 0, longueur);
	        }
	    }	
	}	
}