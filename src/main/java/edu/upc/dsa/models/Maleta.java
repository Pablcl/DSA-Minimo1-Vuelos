package edu.upc.dsa.models;

public class Maleta {

    private String Id;

    public Maleta(String userId) {
        this.Id = userId;
    }

    public Maleta() {}

    public String getId() {
        return Id;
    }

    public void setId(String userId) {
        this.Id = userId;
    }
}
