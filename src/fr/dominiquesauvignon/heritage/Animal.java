package fr.dominiquesauvignon.heritage;

import java.io.Serializable;

public class Animal implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 7350207465655426798L;
	private String couleur;

	public Animal(String couleur) {
		super();
		this.couleur = couleur;
	}

	public String getCouleur() {
		return couleur;
	}

	public void setCouleur(String couleur) {
		this.couleur = couleur;
	}	
	
	public void seDeplacer() {
		System.out.println("Je me déplace");
	}
}