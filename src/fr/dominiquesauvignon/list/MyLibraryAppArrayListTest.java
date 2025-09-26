package fr.dominiquesauvignon.list;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Predicate;
import java.util.stream.Collectors;

import fr.dominiquesauvignon.list.model.Book;

public class MyLibraryAppArrayListTest {

	public static void main(String[] args) {
		// initialisation
		List<Book> listOfBooks = new ArrayList<Book>();
		listOfBooks.add(new Book(1, "Powershell", "Florian BURNEL", 2025));
		listOfBooks.add(new Book(2, "NMAP", "Florian BURNEL", 2025));
		listOfBooks.add(new Book(3, "Windows Server 2025", "Florian BURNEL", 2025));
		listOfBooks.add(new Book(4, "Un voyage vers soi", "Frédéric LENOIR", 2020));
		listOfBooks.add(new Book(5, "Dernière soirée", "Lisa GARDNER", 2025));
		
		// display
		for (Book b : listOfBooks) {
			System.out.println(b);
		}
		
		// saisie de l'année
		Scanner sc = new Scanner(System.in);
		System.out.print("Veuillez saisir l'année : ");
		Integer year = sc.nextInt();
		System.out.println("Vous avez saisie l'année " + year);
			sc.close();
		System.out.println("\nLes livres publiés après cette année (triés par titre) : ");
		
		List<Book> listOfBooksAfter = listOfBooks.stream()
			.filter(b -> b.getYear() > year)
			.sorted(Comparator.comparing(Book::getTitle))
			.collect(Collectors.toList());
		
		// display
		if (listOfBooksAfter.isEmpty())
			System.out.println("Aucun livre après cette année.");
		else
			listOfBooksAfter.forEach(System.out::println);
		}
}