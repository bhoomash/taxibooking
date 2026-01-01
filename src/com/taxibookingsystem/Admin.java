package com.taxibookingsystem;

public class Admin extends User{
    public Admin(String name){
        super(name);
    }
    @Override
    public void showMenu(){
        System.out.println("Welcome "+name+" -Taxi Booking System ");
        System.out.println("1. Register Passenger");
        System.out.println("2. View Taxis");
        System.out.println("3. Book Taxi");
        System.out.println("4. View Bookings");
        System.out.println("5. Search Taxi");
        System.out.println("6. Exit");
    }
}
