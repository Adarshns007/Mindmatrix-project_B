package com.prathamchikitse.app;

public class Hospital {
    private String name;
    private String nameKannada;
    private String address;
    private String phone;
    private double distanceKm;
    private String type;

    public Hospital(String name, String nameKannada, String address, String phone, double distanceKm, String type) {
        this.name = name;
        this.nameKannada = nameKannada;
        this.address = address;
        this.phone = phone;
        this.distanceKm = distanceKm;
        this.type = type;
    }

    public String getName() { return name; }
    public String getNameKannada() { return nameKannada; }
    public String getAddress() { return address; }
    public String getPhone() { return phone; }
    public double getDistanceKm() { return distanceKm; }
    public String getType() { return type; }
}
