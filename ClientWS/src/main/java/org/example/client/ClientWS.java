package org.example.client;

import proxy.BanqueService;
import proxy.BanqueWS;
import proxy.Compte;

import java.util.List;

public class ClientWS {

    public static void main(String[] args) {
        try {

            BanqueWS service = new BanqueWS();
            BanqueService port = service.getBanqueServicePort();
            System.out.println("connexion au service établie\n");



            double montantEuro = 100;
            double montantTn = port.conversionEuroToDT(montantEuro);
            System.out.printf("%.2f EUR = %.2f DT\n\n", montantEuro, montantTn);



            int codeCompte = 2;
            Compte compte = port.getCompte(codeCompte);

            if (compte != null) {
                System.out.println("code: " + compte.getCode());
                System.out.printf("solde: %.2f DT\n", compte.getSolde());
                System.out.println("deate de création: " + compte.getDateCreation());
            } else {
                System.out.println("compte non trouvé");
            }
            System.out.println();



            List<Compte> comptes = port.getComptes();
            System.out.println("nombre de comptes: " + comptes.size());

            for (Compte c : comptes) {
                System.out.printf("code: %d, solde: %.2f DT, date: %s\n",
                        c.getCode(), c.getSolde(), c.getDateCreation());
            }

        } catch (Exception e) {
            System.err.println("erreur: " + e.getMessage());
            e.printStackTrace();
        }
    }
}