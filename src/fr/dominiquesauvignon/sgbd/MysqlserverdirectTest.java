package fr.dominiquesauvignon.sgbd;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MysqlserverdirectTest {

	public static void main(String[] args) {
		List<Fruit> fruits = new ArrayList<>();
		
		String connectionUrl = "jdbc:sqlserver://127.0.0.1:1433;"
				+ "database=fruits;"
				+ "user=Dominique;"
				+ "password=password;"
				+ "encrypt=true;"
				+ "trustServerCertificate=true;";
		       
        try(Connection conn = DriverManager.getConnection(connectionUrl);
		Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM fruits")) 
        {
	        while (rs.next()) {
	            String nom = rs.getString("nom");
	          //  int quantite = rs.getInt("quantite");
	            System.out.println("Fruit: " + nom );
	            fruits.add(new Fruit(nom));
	        }       
        } 
        catch (Exception e) {
            System.err.println("Erreur lors de la lecture de la base de données : " + e.getMessage());
        }

        for (Fruit f : fruits) {
          System.out.println("Fruit => " + f);
        }          
	}
}