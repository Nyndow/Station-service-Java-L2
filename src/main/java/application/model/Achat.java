package application.model;

import java.time.LocalDate;
import application.service.automaID;

public class Achat {
    private String id;
    private String NumProd;
    private String NomClient;
    private LocalDate DateAchat;
    private Long NbrLitre ;

    public Achat(String NumProd, String NomClient, LocalDate DateAchat , Long NbrLitre) {
        this.id = automaID.idAutoma("numAchat", "achat",  "A");
        this.NumProd = NumProd;
        this.NomClient = NomClient;
        this.DateAchat = DateAchat;
        this.NbrLitre = NbrLitre;
    }

    public Achat(String id, String numProd, String nomClient, LocalDate dateAchat, Long nbrLitre) {
        this.id = id;
        this.NumProd = numProd;
        this.NomClient = nomClient;
        this.DateAchat = dateAchat;
        this.NbrLitre = nbrLitre;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNumProd() {
        return NumProd;
    }

    public void setNumProd(String numProd) {
        NumProd = numProd;
    }

    public String getNomClient() {
        return NomClient;
    }

    public void setNomClient(String nomClient) {
        NomClient = nomClient;
    }

    public LocalDate getDateAchat() {
        return DateAchat;
    }

    public void setDateAchat(LocalDate dateAchat) {
        DateAchat = dateAchat;
    }

    public Long getNbrLitre() {
        return NbrLitre;
    }

    public void setNbrLitre(Long nbrLitre) {
        NbrLitre = nbrLitre;
    }
}