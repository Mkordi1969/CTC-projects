
package ordersobject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class OrdersObject {

public class Orders {
    // declare the properties of the Book
    int orderID;
    String Status;
    String ISBN;
    String Username;
    String Employee;
    
    // empty constructor that initializes all properties as "" or 0
    public Orders() {
        orderID = 0;
        Status = "";
        ISBN = "";
        Username = "";
        Employee = "";
    } // end of empty constructor
    
    // constructor which takes all properties as arguments
    public Orders(int id, String status, String isbn, String User, String Emp) {
        orderID = id;
        Status = status;
        ISBN = isbn;
        Username = User;
        Employee = Emp;
    } // end of constructor
    
    //method which utilizes the select function in SQL to access the database from the object 
     public void updateStatus(String status) {
        Status = status;
        try {
            // load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://C:/Users/NCG User/Documents/NOTAmazon Database1.accdb");
                {
                    // execute SQL statement
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("update Orders set Status = 'Shipped', Employee = '" + Employee + "' where ID = '" + orderID + "' and Status = 'Open'");
                   
                    con.close(); // close the connection to the database
                    }
                 // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                } 
        }
            catch (ClassNotFoundException ex) {
            Logger.getLogger(OrdersObject.class.getName()).log(Level.SEVERE, null, ex);
        }
        
            }
         // end of selectByTitle()
     //method which utilizes the select function in SQL to access the database from the object 
     public void newOrder(int id, String Stat, String isbn, String User, String Emp) {
        orderID = id;
        Status = Stat;
        ISBN = isbn;
        Username = User;
        Employee = Emp;
            
        try {
            // load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://C:/Users/NCG User/Documents/NOTAmazon Database1.accdb");
                {
                    // execute SQL statement
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("Insert into Orders " + "values('"+ orderID + "')");
                   
                        con.close(); // close the connection to the database
                    }
                 // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
            Logger.getLogger(OrdersObject.class.getName()).log(Level.SEVERE, null, ex);
        }
        } 
     
     // define getters and setters for all properties
     public int getorderID(){
         return orderID;
     }
     public void setoderID(int id) {
         orderID = id;
     }
     public String getStatus() {
         return Status;
     }
     public void setStatus(String status) {
         Status = status;
     }
     public String getISBN() {
         return ISBN;
     }
     public void setISBN(String isbn) {
         ISBN = isbn;
     }
     public String getUsername() {
         return Username;
     }
     public void setUsername(String User) {
         Username = User;
     }
     public String getEmployee() {
         return Employee;
     }
     public void setEmployee(String Emp) {
         Employee = Emp;
     }
     
     // display method, prints the customer information
    public void display() {
        System.out.println("OrderID: " + getorderID());
        System.out.println("Status: " + getStatus());
        System.out.println("ISBN: " + getISBN());
        System.out.println("Username: " + getUsername());
        System.out.println("Employee: " + getEmployee());
    }
}
}

    

