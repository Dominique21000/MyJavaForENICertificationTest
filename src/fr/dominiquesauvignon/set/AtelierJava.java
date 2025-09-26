package fr.dominiquesauvignon.set;

import java.util.HashSet;
import java.util.Set;

/**
 * Pour travail sur les HashSet
 */
public class AtelierJava {

	private Set<String> participants = new HashSet<>();
	
	public AtelierJava() {
		this.participants = new HashSet<>();
	}
	
	public void addParticipant(String nom) {
		this.participants.add(nom);
	}

	public void removeParticipant(String nom) {
		this.participants.remove(nom);
	}
	
	public boolean isParticipantRegistered(String nom) {
		return this.participants.contains(nom);		
	}
		
	public void displayParticipants() {
		System.out.println("\nListes des participants : ");
		System.out.println("---------------------------");
		for (String elt : this.participants) {
			System.out.println(elt.toString());
		}
	}
	
	public static void main(String[] args) {
		AtelierJava atelier = new AtelierJava();
		atelier.addParticipant("Alice");
		atelier.addParticipant("Bod");
		atelier.addParticipant("Charlie");
		atelier.addParticipant("Alice");
		atelier.removeParticipant("Bob");
		System.out.println("Charlie est-il inscrit : " + atelier.isParticipantRegistered("Charlie"));
		atelier.displayParticipants();
	}
}


/**
 * 1. Pourquoi HashSet ? pour empêcher les doublons le plus en amont possible ?
 * 2. Que se passe-t-il si on essayer d'ajouter une nom déjà présent ? Rien, si ce n'est que ça ne l'ajoute pas.
 * 3. Modifier ce programme pour conserver l'ordre ? En fait un TreeSet ?
 * 
 * Réponse : 
 * 1. garanti l'unicité + opération rapides
 * 2. ignoré
 * 3. => LinkedHashSet à la place.
 */

