
package Business;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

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
    
    // method which utilizes the select function in SQL to access the database information
    public void selectDB(String status) {
        Status = status;
        try {
            // load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://D://Documents - Data Drive//01. School//CIST 2931 - Adv Sys Proj//Planning & Design//Not-Amazon-main//NOTAmazon-Database.accdb");
                {
                    // execute SQL statement
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("select * from Orders where Status='" + Status + "'");
                    //process result set
                    while(rs.next()) {
                        orderID = rs.getInt("ID"); // store the numerical ID from the database
                        ISBN = rs.getString("ISBN"); // store the password from the database
                        Username = rs.getString("Username"); // store the first name from the database
                        Employee = rs.getString("Employee"); // store the last name from the database
                        
                        con.close(); // close the connection to the database
                    }
                } // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Orders.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(Orders.class.getName()).log(Level.SEVERE, null, ex);
            }
        } // end of selectDB()
    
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
                Logger.getLogger(Orders.class.getName()).log(Level.SEVERE, null, ex);
                } 
        }
            catch (ClassNotFoundException ex) {
            Logger.getLogger(Orders.class.getName()).log(Level.SEVERE, null, ex);
        }
        
            }
         // end of selectByTitle()
     //method which utilizes the select function in SQL to access the database from the object 
     public void newOrder(int id, String Stat, String isbn, String User) {
        orderID = id;
        Status = Stat;
        ISBN = isbn;
        Username = User;
            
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
                    ResultSet rs = stmt.executeQuery("Insert into Orders (ID, Status, ISBN, Username) " + "values('"+ orderID + "', '" + Status + "', '" + ISBN + "', '" + Username + "', '" + Employee + "')");
                   
                        con.close(); // close the connection to the database
                    }
                 // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Orders.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
            Logger.getLogger(Orders.class.getName()).log(Level.SEVERE, null, ex);
        }
        } 
     
     public int getNextID(){
        try {
            // load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://D://Documents - Data Drive//01. School//CIST 2931 - Adv Sys Proj//Planning & Design//Not-Amazon-main//NOTAmazon-Database.accdb");
                {
                    // execute SQL statement
                    Statement stmt = con.createStatement();
                    ResultSet rs = stmt.executeQuery("select * from Orders");
                    //process result set
                    while(rs.next()) {
                        orderID = rs.getInt("ID"); // store the numerical ID from the database
                    }
                    con.close(); // close the connection to the database
                } // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        return orderID += 1;
        } // end of getNextID()
     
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

    

