package application.model;

import application.service.automaID;

public class Service {
    private String id;
    private String service;
    private Long prix;

    public Service(String service, Long prix) {
        this.id = automaID.idAutoma("numService", "service",  "S");
        this.service = service;
        this.prix = prix;
    }

    public Service(String id, String service, Long prix) {
        this.id = id;
        this.service = service;
        this.prix = prix;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getService() {
        return service;
    }

    public void setService(String service) {
        this.service = service;
    }

    public Long getPrix() {
        return prix;
    }

    public void setPrix(Long prix) {
        this.prix = prix;
    }
}