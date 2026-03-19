/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.*;
import java.sql.Connection;
/**
 *
 * @author valer
 */
public class Database 
{
    private static final String url = "jdbc:mysql://127.0.0.1:3306/train_station";
    private static final String user = "root";
    private static final String password = "";
    
    public static Connection getConnection() throws SQLException 
    {
        return DriverManager.getConnection(url, user, password);
    }
 
    
    public static void insertTicket(TrainTicket ticket) 
    {
        
 
        try 
        {
            Connection conn = getConnection();
            Statement stmt = conn.createStatement();
            
            String sql = "INSERT INTO tickets (passenger_name, destination, ticket_class, base_price, final_price) VALUE ('"
                    + ticket.getPassengerName() + "', '"
                    + ticket.getDestination() + "', '"
                    + ticket.getTicketClass() + "', "
                    + ticket.getBasePrice() + ", "
                    + ticket.finalPrice() + ")";
            
            int rows = stmt.executeUpdate(sql);
            
 
            if (rows > 0)
                System.out.println("Ticket saved for: " + ticket.getPassengerName());
        } 
        catch (SQLException e) 
        {
            System.err.println("Database error: " + e.getMessage());
        }
    }
 
    
    public static void main(String[] args) 
    {
        System.out.println("Testing connection...");
 
        try (Connection conn = getConnection()) 
        {
            if (conn != null)
                System.out.println("Connected successfully to: " + url);
        } 
        catch (SQLException e) 
        {
            System.err.println("Connection failed: " + e.getMessage());
            return;
        }
 
        // insert a test ticket to confirm everything works
        System.out.println("\nInserting test ticket...");
        TrainTicket testTicket = new TrainTicket("Test Passenger", "Durban", "Business", 200.00);
        insertTicket(testTicket);
 
        System.out.println("\nTest ticket details:");
        System.out.println(testTicket);
        System.out.println("\nCheck your tickets table in MySQL Workbench to confirm.");
    }
}
 //reference: Farrell, Joyce. Java Programming. 10th ed., S.L., Cengage Learning, 2022.  