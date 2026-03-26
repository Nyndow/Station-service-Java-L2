package application.model;

import application.service.automaID;

import java.time.LocalDate;

public class Entree {
    private String id;
    private String NumProd;
    private LocalDate DateEntree;
    private Long StockEntree;

    public Entree(String NumProd, LocalDate DateEntree, Long StockEntree) {
        this.id = automaID.idAutoma("numEntree", "entree",  "E");
        this.NumProd = NumProd;
        this.DateEntree = DateEntree;
        this.StockEntree = StockEntree;
    }

    public Entree(String id, String numProd, LocalDate dateEntree, Long stockEntree) {
        this.id = id;
        NumProd = numProd;
        DateEntree = dateEntree;
        StockEntree = stockEntree;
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

    public LocalDate getDateEntree() {
        return DateEntree;
    }

    public void setDateEntree(LocalDate dateEntree) {
        DateEntree = dateEntree;
    }

    public Long getStockEntree() {
        return StockEntree;
    }

    public void setStockEntree(Long stockEntree) {
        StockEntree = stockEntree;
    }
}