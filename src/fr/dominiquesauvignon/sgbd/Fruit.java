package fr.dominiquesauvignon.sgbd;

public class Fruit {

	String nom;

	public Fruit(String nom) {
		super();
		this.nom = nom;
	}
	
	

	public String getNom() {
		return nom;
	}


	public void setNom(String nom) {
		this.nom = nom;
	}


	@Override
	public String toString() {
		return "Fruit [nom=" + nom + "]";
	}
	
	
}
