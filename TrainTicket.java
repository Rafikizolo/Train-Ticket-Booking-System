/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author valer
 */
public class TrainTicket
{
    private String passengerName;
    private String destination;
    private String ticketClass;
    private double basePrice;
    
    public TrainTicket (String p, String d, String t, double b)
    {
        passengerName = p;
        destination = d;
        ticketClass = t;
        basePrice = b;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public String getDestination() {
        return destination;
    }

    public String getTicketClass() {
        return ticketClass;
    }

    public double getBasePrice() {
        return basePrice;
    }
    
    public double finalPrice() 
    {
       if (ticketClass.equalsIgnoreCase("Business")) 
       {
           return basePrice * 1.5;
       } 
       else
       {
            return basePrice;
       }
    }
    
    @Override
    public String toString()
    {
        
        return "----- Train Ticket -----\n" +
           "Passenger: " + passengerName + "\n" +
           "Destination: " + destination + "\n" +
           "Class: " + ticketClass + "\n" +
           "Price: R" + finalPrice();
    }
            
}
 //reference: Farrell, Joyce. Java Programming. 10th ed., S.L., Cengage Learning, 2022.  