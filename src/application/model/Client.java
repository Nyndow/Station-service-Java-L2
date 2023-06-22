package application.model;

public class Client {
    private String CIN;
    private String nomClient;

    public Client(String CIN , String nomClient) {
        this.CIN = CIN ;
        this.nomClient = nomClient;
    }
    public String getCIN() {
        return CIN;
    }

    public void setCIN(String CIN) {
        this.CIN = CIN;
    }


    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }
}