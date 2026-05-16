package com.example.firstapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.boot.CommandLineRunner;
import com.example.firstapp.entities.Voyage;
import com.example.firstapp.repositories.VoyageRepository;
import java.util.Date;
import com.example.firstapp.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import com.example.firstapp.entities.MyUser;
import com.example.firstapp.services.UserService;
import java.util.Arrays;

@SpringBootApplication
public class FirstappApplication {

	@Autowired
	private UserRepository userRepository;

	public static void main(String[] args) {
		SpringApplication.run(FirstappApplication.class, args);
	}
	
	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	

	@Bean
	CommandLineRunner testDatabase(UserRepository userRepository) {
		return args -> {
			try {
				long count = userRepository.count();
				System.out.println("Nombre d'utilisateurs dans la base : " + count);
			} catch (Exception e) {
				System.err.println("Erreur de connexion à la base de données : " + e.getMessage());
				e.printStackTrace();
			}
		};
	}

	@Bean
	CommandLineRunner initUsers(UserService userService) {
		return args -> {
			try {
				userService.createAdminIfNotExists();
				System.out.println("Configuration des utilisateurs terminée");
			} catch (Exception e) {
				System.err.println("Erreur lors de l'initialisation des utilisateurs : " + e.getMessage());
			}
		};
	}

	@Bean
	CommandLineRunner initVoyages(VoyageRepository voyageRepository) {
		return args -> {
			try {
				if (voyageRepository.count() == 0) {
					System.out.println("Base de données des voyages vide. Insertion de données de test...");
					
					Voyage v1 = new Voyage("Paris, France", "Découvrez la magie de Paris", new Date(), 7, 1200.0, 20, "Culturel");
					v1.setImage("https://images.unsplash.com/photo-1502602898657-3e91760cbb34?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3");
					
					Voyage v2 = new Voyage("Tokyo, Japon", "Explorez la métropole futuriste et ses traditions", new Date(), 14, 2500.0, 15, "Découverte");
					v2.setImage("https://images.unsplash.com/photo-1540959733332-eab4deabeeaf?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3");
					
					Voyage v3 = new Voyage("Marrakech, Maroc", "Plongez dans les couleurs et les saveurs de Marrakech", new Date(), 5, 450.0, 30, "Aventure");
					v3.setImage("https://images.unsplash.com/photo-1597212618440-806262de4f6b?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3");
					
					Voyage v4 = new Voyage("Bali, Indonésie", "Détente sur les plages paradisiaques de Bali", new Date(), 10, 1800.0, 10, "Détente");
					v4.setImage("https://images.unsplash.com/photo-1537996194471-e657df975ab4?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3");
					
					Voyage v5 = new Voyage("New York, USA", "Vivez l'effervescence de la Grosse Pomme", new Date(), 8, 2000.0, 25, "Urbain");
					v5.setImage("https://images.unsplash.com/photo-1496442226666-8d4d0e62e6e9?w=500&auto=format&fit=crop&q=60&ixlib=rb-4.0.3");

					voyageRepository.saveAll(Arrays.asList(v1, v2, v3, v4, v5));
					System.out.println("Données de test des voyages insérées avec succès.");
				} else {
					System.out.println("La base de données contient déjà des voyages, aucune insertion nécessaire.");
				}
			} catch (Exception e) {
				System.err.println("Erreur lors de l'initialisation des voyages : " + e.getMessage());
			}
		};
	}

}
