package view;

import java.util.List;
import java.util.Scanner;

import entity.Dette;

public class DetteView {

    public Scanner sc = new Scanner(System.in);
    private static int idGen = 1;

    public Dette saisieDette(){

        System.out.println("Entrer la date :");
        String date = sc.nextLine();

        System.out.println("Entrer le montant de la dette :");
        double montant = sc.nextDouble();
        sc.nextLine();

        return new Dette(idGen++, date, montant);
    }

    public int saisirIdDette(){

    System.out.println("Entrer l'id de la dette :");

    return sc.nextInt();
    }

    public void afficherDette(List<Dette> dettes){

        for (Dette dette : dettes) {
            dette.toChiane();
        }
    }
}