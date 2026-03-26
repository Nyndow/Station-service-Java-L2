package application.model;

public class RankingEntry {
    private String nameOrMonth;
    private Long price;

    public RankingEntry(String nameOrMonth, Long price) {
        this.nameOrMonth = nameOrMonth;
        this.price = price;
    }

    public String getNameOrMonth() {
        return nameOrMonth;
    }

    public void setNameOrMonth(String nameOrMonth) {
        this.nameOrMonth = nameOrMonth;
    }

    public Long getPrice() {
        return price;
    }

    public void setPrice(Long price) {
        this.price = price;
    }
}
