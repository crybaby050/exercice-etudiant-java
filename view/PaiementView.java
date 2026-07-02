package view;

import java.util.List;
import java.util.Scanner;

import entity.Paiement;

public class PaiementView {

    private Scanner sc = new Scanner(System.in);

    public Paiement saisirPaiement(){

        System.out.println("Entrer la date du paiement :");
        String date = sc.nextLine();

        System.out.println("Entrer le montant :");
        double montant = sc.nextDouble();
        sc.nextLine();

        return new Paiement(date, montant);
    }

    public void afficherPaiements(List<Paiement> paiements){

        for(Paiement paiement : paiements){
            paiement.toChaine();
        }
    }
}