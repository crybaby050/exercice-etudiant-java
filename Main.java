import java.util.Scanner;

import entity.Client;
import entity.Dette;
import service.ClientService;
import service.DetteService;
import view.ClientView;
import view.DetteView;
import entity.Paiement;
import service.PaiementService;
import view.PaiementView;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    private static ClientService cls = new ClientService();
    private static ClientView clv = new ClientView();
    private static DetteView dv = new DetteView();
    private static DetteService ds = new DetteService();
    private static PaiementView pv = new PaiementView();
    private static PaiementService ps = new PaiementService();



    public static void main(String[] args) {

        int choix = -1;
        while (choix != 0) {
            System.out.println("1. Ajouter un client");
            System.out.println("2. Afficher les clients");
            System.out.println("3. Ajouter une dette à un client");
            System.out.println("4. Afficher les dettes d'un client");
            System.out.println("5. Afficher toutes les dettes");
            System.out.println("6. Ajouter un paiement");
            System.out.println("7. Afficher les paiements d'un client");
            System.out.println("8. Afficher tous les paiements");
            System.out.println("0. Quitter");
            System.out.print("Choix : ");
            choix = sc.nextInt();

            switch (choix) {
                case 1: 
                    Client client = clv.saisirClient();
                    cls.ajouterClient(client);
                    break;

                case 2:
                    clv.afficherAllClient(cls.listerClients());
                break;

                case 3:
                    String num = clv.saisieTelephone();
                    Client cli = cls.findClientByTel(num);
                    if (cli != null) {
                        Dette dette = dv.saisieDette();
                        dette.setClient(cli);
                        cli.ajoutDette(dette);
                        ds.ajouterDette(dette);
                    }else{
                        System.out.println("ki ngay weur nekou fi !!!");
                    }
                break;

                case 4:
                    String nume = clv.saisieTelephone();
                    Client clie = cls.findClientByTel(nume);
                    if (clie != null) {
                        dv.afficherDette(clie.getDettes());
                    }else{
                        System.out.println("ki ngay weur nekou fi !!!");
                    }
                    break;

                case 5:
                    dv.afficherDette(ds.listerDettes());
                    break;

                case 6:
                        String telPaiement = clv.saisieTelephone();
                        Client clientPaiement = cls.findClientByTel(telPaiement);

                        if(clientPaiement != null){
                            if(clientPaiement.getDettes().isEmpty()){

                                System.out.println("Ce client n'a aucune dette");
                            
                            }else{
                            
                                System.out.println("Liste des dettes :");
                            
                                dv.afficherDette(clientPaiement.getDettes());
                            
                                int idDette = dv.saisirIdDette();
                            
                                Dette dette = ds.findDetteById(idDette);
                            
                                if(dette != null){
                                
                                    Paiement paiement = pv.saisirPaiement();
                                                                    
                                    boolean ok = dette.effectuerPaiement(
                                            paiement.getMontant()
                                    );
                                    
                                    if(ok){
                                    
                                        paiement.setClient(clientPaiement);
                                        paiement.setDette(dette);
                                    
                                        clientPaiement.ajouterPaiement(paiement);
                                        dette.ajouterPaiement(paiement);
                                    
                                        ps.ajouterPaiement(paiement);
                                    
                                        System.out.println("Paiement ajouté avec succès");
                                    
                                    }else{
                                    
                                        System.out.println(
                                            "Montant du paiement invalide"
                                        );
                                    
                                    }
                                
                                }else{
                                
                                    System.out.println("Dette introuvable");
                                }
                            }
                        
                        }else{
                        
                            System.out.println("Client introuvable");
                        }
                    
                    break;

                case 7:

                        String telClient = clv.saisieTelephone();

                        Client clientRecherche = cls.findClientByTel(telClient);

                        if(clientRecherche != null){
                        
                            pv.afficherPaiements(clientRecherche.getPaiements());
                        
                        }else{
                        
                            System.out.println("Client introuvable");
                        }
                    
                    break;

                case 8:
                    pv.afficherPaiements(ps.listerPaiements());
                break;

                case 0: System.out.println("Au revoir."); 
                    break;

                default: System.out.println("Choix invalide.");
            }
        }
        
    }
}