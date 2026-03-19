/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author valer
 */
public class TrainTicketReservation 
{
    public static ArrayList<TrainTicket> searchByDestination(ArrayList<TrainTicket> tickets, String destination)
  {
      ArrayList<TrainTicket> results = new ArrayList<>();
      
      for (TrainTicket t : tickets)
      {
          if (t.getDestination().equalsIgnoreCase(destination))
          {
              results.add(t);
          }
      }
      return results;
  }
  //
    
  public static void main(String[] args)
  {
      int option;
      ArrayList<TrainTicket> tickets = new ArrayList<>();
      
      do
      {
        String passengerName = JOptionPane.showInputDialog(null, "Enter your name: ");
        String destination = JOptionPane.showInputDialog(null, "Enter your destination: ");
        String ticketClass = JOptionPane.showInputDialog(null, "Enter your class (economy/Business)");
      
        
      
        if (!ticketClass.equalsIgnoreCase("Economy") && !ticketClass.equalsIgnoreCase("Business")) 
        {
                JOptionPane.showMessageDialog(null,"Error: Invalid ticket class!");
                return;
        }
      
        double basePrice = 0.0;
        try 
        {
            String priceInput = JOptionPane.showInputDialog(null, "Enter the base price: ");
            basePrice = Double.parseDouble(priceInput);
          
          
        }
        catch (NumberFormatException e)
        {
            JOptionPane.showMessageDialog(null, "Error: Please enter a valid number for price")  ;
        }
      
        TrainTicket finalTicket = new TrainTicket(passengerName, destination, ticketClass, basePrice);
      
        tickets.add(finalTicket);
       
        Database.insertTicket(finalTicket);
        
        
        option = JOptionPane.showConfirmDialog(null, "Do you want to add another ticket ?", "Continue", JOptionPane.YES_NO_OPTION);
      
      } while (option == JOptionPane.YES_OPTION);
      
     if (tickets.isEmpty())
     {
         JOptionPane.showMessageDialog(null, "No tickets were created.");
     }
     else 
     {
         for (TrainTicket t : tickets)
        {
            JOptionPane.showMessageDialog(null, t) ;
        }
     }
     
     // Search ticket by destination method is in the jrame form file under the serach button 
 }
      
   //reference: Farrell, Joyce. Java Programming. 10th ed., S.L., Cengage Learning, 2022.   
      
      
      
  
     
}  
 
 
      
   
   

