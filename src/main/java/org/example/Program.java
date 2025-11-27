package org.example;

import java.time.LocalDate;

public class Program {
    public static void main(String[] args) {

        Client client = new Client("AA12345", "Bennani", "Sara", "0612345678");

        Compte compte = new Compte("CPT1001", LocalDate.now(), client);

        compte.ajouterOperation(new Operation(LocalDate.of(2024, 1, 5), 2000, "VERS"));
        compte.ajouterOperation(new Operation(LocalDate.of(2024, 1, 10), 500, "RETR"));
        compte.ajouterOperation(new Operation(LocalDate.of(2024, 1, 2), 1000, "VERS"));
        compte.ajouterOperation(new Operation(LocalDate.of(2024, 1, 15), 300, "RETR"));

        compte.afficherDetails();
    }
}
