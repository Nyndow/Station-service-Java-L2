package application.model;

import application.service.automaID;

public class Produit {
    private String id;
    private String Designation;
    private Long Stock;
    private Long PrixProduit;

    public Produit(String Designation, Long Stock, Long PrixProduit) {
        this.id = automaID.idAutoma("numProduit", "produit",  "P");
        this.Designation = Designation;
        this.Stock = Stock;
        this.PrixProduit = PrixProduit;
    }

    public Produit(String id, String Designation, Long Stock, Long PrixProduit){
        this.id = id;
        this.Designation = Designation;
        this.Stock = Stock;
        this.PrixProduit = PrixProduit;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDesignation() {
        return Designation;
    }

    public void setDesignation(String designation) {
        Designation = designation;
    }

    public Long getStock() {
        return Stock;
    }

    public void setStock(Long stock) {
        Stock = stock;
    }

    public Long getPrixProduit() {
        return PrixProduit;
    }

    public void setPrixProduit(Long prixProduit) {
        PrixProduit = prixProduit;
    }
}