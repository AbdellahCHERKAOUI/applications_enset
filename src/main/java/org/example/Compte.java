package org.example;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Compte {

    private String numero;
    private LocalDate dateCreation;
    private Client client;
    private List<Operation> operations;
    private double solde;

    public Compte(String numero, LocalDate dateCreation, Client client) {
        this.numero = numero;
        this.dateCreation = dateCreation;
        this.client = client;
        this.operations = new ArrayList<>();
        this.solde = 0;
    }

    public void ajouterOperation(Operation op) {
        operations.add(op);

        if (op.getType().equals("VERS")) {
            solde += op.getMontant();
        } else if (op.getType().equals("RETR")) {
            solde -= op.getMontant();
        }
    }

    public double getSolde() {
        return solde;
    }

    public void afficherDetails() {
        operations.sort(Comparator.comparing(Operation::getDate));

        System.out.println("=== DÉTAIL DU COMPTE ===");
        System.out.println(
                "Numéro : " + numero +
                        "\nDate création : " + dateCreation +
                        "\nClient : " + client +
                        "\n\n--- Opérations (triées) ---"
        );

        for (Operation op : operations) {
            System.out.println(op);
        }

        System.out.println("\nSolde final : " + solde + " DH");
    }

}
