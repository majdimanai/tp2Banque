package org.example.service;

import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;

import org.example.metier.Compte;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@WebService(serviceName = "BanqueWS")
public class BanqueService {


    private List<Compte> comptes;

    public BanqueService() {

        comptes = new ArrayList<>();
        comptes.add(new Compte(1, 5000.0, new Date()));
        comptes.add(new Compte(2, 12000.0, new Date()));
        comptes.add(new Compte(3, 8500.0, new Date()));
    }


    @WebMethod(operationName = "conversionEuroToDT")
    public double conversion(@WebParam(name = "montant") double montant) {

        return montant * 3.3;
    }


    @WebMethod(operationName = "getCompte")
    public Compte getCompte(@WebParam(name = "code") int code) {
        for (Compte compte : comptes) {
            if (compte.getCode() == code) {
                return compte;
            }
        }

        return null;
    }


    @WebMethod(operationName = "getComptes")
    public List<Compte> getComptes() {
        return comptes;
    }
}