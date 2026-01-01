package com.taxibookingsystem;

public class Booking {
    private Passenger passenger;
    private Taxi taxi;
    private String date;
    public Booking(Passenger passenger,Taxi taxi,String date){
        this.passenger=passenger;
        this.taxi=taxi;
        this.date=date;
    }
    public void display(){
        System.out.println("Passeneger: "+passenger.getName()+"("+passenger.getContact()+")");
        System.out.println("Taxi No: "+taxi.getTaxino()+" From: "+taxi.getSource()+" To: "+taxi.getDestination()+" Price: "+taxi.getPrice());
        System.out.println("Date: "+date+" Rs."+taxi.getPrice());
    }
}
