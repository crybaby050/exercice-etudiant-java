package repository;

import java.util.ArrayList;
import java.util.List;

import entity.Paiement;

public class PaiementRepository {

    private static List<Paiement> paiements = new ArrayList<>();

    public static void ajouterPaiement(Paiement paiement){
        paiements.add(paiement);
    }

    public static List<Paiement> getPaiements(){
        return paiements;
    }
}