package entity;

import java.util.ArrayList;
import java.util.List;

public class Dette {

    private int id;
    private String date;
    private double montant;
    private Client client;
    private List<Paiement> paiements = new ArrayList<>();

    public Dette(int id, String date, double montant){
        this.id = id;
        this.date = date;
        this.montant = montant;
    }

    public int getId() {
        return id;
    }

    public String getDate() {
        return date;
    }

    public double getMontant() {
        return montant;
    }

    public Client getClient() {
        return client;
    }

    public List<Paiement> getPaiements() {
        return paiements;
    }

    public void ajouterPaiement(Paiement paiement) {
        paiements.add(paiement);
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setMontant(double montant) {
        this.montant = montant;
    }

    public boolean effectuerPaiement(double montantPaiement){
    
        if(montantPaiement <= 0){
            return false;
        }
    
        if(montantPaiement > montant){
            return false;
        }
    
        montant -= montantPaiement;
    
        return true;
    }

    public void toChiane() {
        System.out.println("----------------------------------------------------");
        System.out.println("Id : " + id );
        System.out.println("Date : " + date);
        System.out.println("Montant : " + montant );
        System.out.println("Client : " + client.getNom());
        System.out.println("-----------------------------------------------------");
    }
}