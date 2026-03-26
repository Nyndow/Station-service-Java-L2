package application.model;

public class Client {
    private String numClient;
    private String nomClient;

    public Client(String numClient, String nomClient) {
        this.numClient = numClient;
        this.nomClient = nomClient;
    }

    public String getNumClient() {
        return numClient;
    }

    public void setNumClient(String numClient) {
        this.numClient = numClient;
    }

    public String getNomClient() {
        return nomClient;
    }

    public void setNomClient(String nomClient) {
        this.nomClient = nomClient;
    }

    // For backward compatibility with views using CIN
    @Deprecated
    public String getCIN() {
        return numClient;
    }

    @Deprecated
    public void setCIN(String numClient) {
        this.numClient = numClient;
    }
}