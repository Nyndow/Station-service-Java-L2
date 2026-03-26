package application.model;

import application.service.automaID;

import java.time.LocalDate;

public class Entretien {
    private String id;
    private String NumServ;
    private Long NumFacture;
    private String Immatriculation;
    private String NomClient;
    private LocalDate DateEntretien ;

    public Entretien(String NumServ, Long NumFacture , String Immatriculation, String NomClient , LocalDate DateEntretien) {
        this.id = automaID.idAutoma("numEntretien", "entretien",  "G");
        this.NumServ = NumServ;
        this.NumFacture = NumFacture;
        this.Immatriculation = Immatriculation;
        this.NomClient = NomClient;
        this.DateEntretien = DateEntretien;
        }

    public Entretien(String id, String numServ, Long numFacture, String immatriculation, String nomClient, LocalDate dateEntretien) {
        this.id = id;
        this.NumServ = numServ;
        this.NumFacture = numFacture;
        this.Immatriculation = immatriculation;
        this.NomClient = nomClient;
        this.DateEntretien = dateEntretien;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumServ() {
        return NumServ;
    }

    public void setNumServ(String numServ) {
        NumServ = numServ;
    }

    public Long getNumFacture() {
        return NumFacture;
    }

    public void setNumFacture(Long numFacture) {
        NumFacture = numFacture;
    }

    public String getImmatriculation() {
        return Immatriculation;
    }

    public void setImmatriculation(String immatriculation) {
        Immatriculation = immatriculation;
    }

    public String getNomClient() {
        return NomClient;
    }

    public void setNomClient(String nomClient) {
        NomClient = nomClient;
    }

    public LocalDate getDateEntretien() {
        return DateEntretien;
    }

    public void setDateEntretien(LocalDate dateEntretien) {
        DateEntretien = dateEntretien;
    }
}