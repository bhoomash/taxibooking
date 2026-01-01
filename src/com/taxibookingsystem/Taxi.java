package com.taxibookingsystem;

public class Taxi {
    private String taxino;
    private String source;
    private String destination;
    private double price;
    public Taxi(String taxino, String source,String destination,Double price){
        this.taxino=taxino;
        this.source=source;
        this.destination=destination;
        this.price=price;
    }
    public String getTaxino(){
        return taxino;
    }
    public String getSource(){
        return source;
    }
    public String getDestination(){
        return destination;
    }
    public double getPrice(){
        return price;
    }
}
