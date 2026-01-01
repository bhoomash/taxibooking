package com.taxibookingsystem;
import java.util.*;
public class TaxiBookingApp {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        Admin admin=new Admin("Admin");
        ArrayList <Passenger> passengers=new ArrayList<>();
        ArrayList <Taxi> taxis=new ArrayList<>();
        ArrayList <Booking> bookings=new ArrayList<>();
        taxis.add(new Taxi("TN-01-1234","Airport","Downtown",500.00));
        taxis.add(new Taxi("TN-02-5678","Downtown","Mall",300.00));
        taxis.add(new Taxi("TN-03-9101","Mall","University",400.00));
        int passengerIdCounter=1;
        while(true){
            admin.showMenu();
            System.out.println("Enter your choice: ");
            int choice=in.nextInt();
            in.nextLine();
            switch(choice){
                case 1:
                    System.out.println("Enter Passenger Name: ");
                    String name=in.nextLine();
                    System.out.println("Enter Passenger Contact: ");
                    String contact=in.nextLine();
                    passengers.add(new Passenger(passengerIdCounter++,name,contact));
                    System.out.println("Passenger Registered Successfully.");
                    break;
                case 2:
                    System.out.println("Available Taxis:");
                    for(Taxi taxi:taxis){
                        System.out.println("Taxi No: "+taxi.getTaxino()+" From: "+taxi.getSource()+" To: "+taxi.getDestination()+" Rs: "+taxi.getPrice());
                    }
                    break;
                case 3:
                    if(passengers.isEmpty()){
                        System.out.println(" Please register a passenger first.");
                        break;
                    }
                    System.out.println("Passengers List:");
                    for(Passenger p:passengers){
                        System.out.println("ID: "+p.getId()+" Name: "+p.getName());
                    }
                    System.out.println("Enter Passenger ID: ");
                    int pid=in.nextInt();
                    in.nextLine();
                    Passenger selectedPassenger=null;
                    for(Passenger p:passengers){
                        if(p.getId()==pid){
                            selectedPassenger=p;
                            break;
                        }
                    }
                    if(selectedPassenger==null){
                        System.out.println("Invalid Passenger ID.");
                        break;
                    }
                    System.out.println("Taxis: ");
                    for(int i=0;i<taxis.size();i++){
                        System.out.println((i+1)+". "+taxis.get(i).getTaxino()+" From: "+taxis.get(i).getSource());
                    }
                    System.out.println("Choose Taxi Number: ");
                    int fid=in.nextInt();
                    in.nextLine();
                    System.out.println("Enter Booking Date (YYYY-MM-DD): ");
                    String date=in.nextLine();
                    if(fid<1 || fid>taxis.size()){
                        System.out.println("Invalid Taxi Choice.");
                        break;
                    }
                    bookings.add(new Booking(selectedPassenger,taxis.get(fid-1),date));
                    System.out.println("Booking Successful for "+selectedPassenger.getName());
                    break;
                case 4:
                    if(bookings.isEmpty()){
                        System.out.println("No bookings available.");
                        break;
                    }
                    System.out.println("All Bookings:");
                    for(Booking b:bookings){
                        b.display();
                        System.out.println("-------------------");
                    }
                    break;
                case 5:
                    System.out.println("Enter Source: ");
                    String source=in.nextLine().toLowerCase();
                    System.out.println("Enter Destination: ");
                    String destination=in.nextLine().toLowerCase();
                    System.out.println("Taxis from "+source+" to "+destination+":");
                    boolean found=false;
                    for(Taxi taxi:taxis){
                        if(taxi.getSource().toLowerCase().equals(source) && taxi.getDestination().toLowerCase().equals(destination)){
                            System.out.println("Taxi No: "+taxi.getTaxino()+" From: "+taxi.getSource()+" To: "+taxi.getDestination()+" Price: "+taxi.getPrice());
                            found=true;
                        }
                    }
                    if(!found){
                        System.out.println("No taxis found for the given route.");
                    }
                    break;  
                case 6:
                    System.out.println("Exiting...");
                    in.close();
                    System.exit(0);
                    break;
                default:                       
                   System.out.println("Invalid choice. Please try again.");
            }
        }
    
    }
}
