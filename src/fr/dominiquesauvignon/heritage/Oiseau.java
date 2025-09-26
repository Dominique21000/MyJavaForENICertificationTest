package fr.dominiquesauvignon.heritage;

public class Oiseau extends Animal {

	private String couleurBec; 
	
	public Oiseau(String couleur, String couleurBec) {
		super(couleur);
		this.couleurBec = couleurBec;		
	}
	
	public void seDeplacer() {
		System.out.println("Je vole !");
	}	
}