package fr.dominiquesauvignon.date;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.Locale;



public class MyDateTest {

	public static void main(String[] args) {

		/**
		* Écris un programme Java qui :
		*
		* 1- Crée une date correspondant au 1er janvier 2025.
		* 2 - Ajoute 3 mois et 15 jours à cette date.
		* 3 - Affiche le jour de la semaine correspondant à cette nouvelle date (par exemple "mercredi").
		* 4 - Formate la date finale au format "dd MMMM yyyy" (exemple : "15 avril 2025").
		*/
		
		// 1 
		LocalDate myDate = LocalDate.of(2025,01,01);
		System.out.println("La date est : " + myDate.toString());
		
		
		// 2 
		LocalDate dateplus = myDate.plusMonths(3).plusDays(15);
		System.out.println(dateplus.toString());
		
		// 3 
		String jourSemaine = dateplus
				.getDayOfWeek()
				.getDisplayName(TextStyle.FULL, Locale.FRENCH);
		System.out.println("Le jour est : " + jourSemaine);
		
		// 4 - formatage de la fate finale
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MM yyyy");
		String dateFormatee = dateplus.format(formatter);
		System.out.println("La date est : " + dateFormatee);

	}

}
