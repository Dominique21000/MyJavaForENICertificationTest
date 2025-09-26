package fr.dominiquesauvignon.date;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateWithLeChatTest {

	public static void main(String[] args) {
		// 2
		LocalDate aujourdhui = LocalDate.now();
		System.out.println("Aujourd'hui : " + aujourdhui);
		
		LocalDate dateSpecifique = LocalDate.of(2025, 3, 29);
		System.out.print("Le 23 septembre 2025 : " + dateSpecifique);
		
		// 3 + plus un nombre de jour
		LocalDate dansDixJours = aujourdhui.plusDays(10);
		System.out.println("dans 10 jours : " + dansDixJours);
		
		// 4 + diff entre 2 dates
		long diff = ChronoUnit.DAYS.between(
			    LocalDate.of(2025, 8, 25),
			    LocalDate.of(2025, 9, 23)
			  );
		System.out.println("Diff entre 25/08/2025 et 23/09/2025 : " + diff);
		
	}

}
