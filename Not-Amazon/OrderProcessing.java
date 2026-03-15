
package Business;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Tyler Crouch
 */
public class OrderProcessing {
    int EmployeeID;
    String Username;
    String Password;
    String FirstName;
    String LastName;
    
    public OrderProcessing() {
        EmployeeID = 0;
        Username = "";
        Password = "";
        FirstName = "";
        LastName = "";
    }
    
    public OrderProcessing(int EmpID, String User, String Pass, String FN, String LN){
        EmployeeID = EmpID;
        Username = User;
        Password = Pass;
        FirstName = FN;
        LastName = LN;
    }
    
    public void selectDB(String userID) {
        Username = userID;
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
                    ResultSet rs = stmt.executeQuery("select * from OrderProcessing where Username = '" + Username + "'");
                    //process result set
                    while(rs.next()) {
                        EmployeeID = rs.getInt("ID"); // store the numerical ID from the database
                        Password = rs.getString("Password"); // store the first name from the database
                        FirstName = rs.getString("First Name"); // store the last name from the database
                        LastName = rs.getString("Last Name"); // store the address from the database
                        
                        con.close(); // close the connection to the database
                    }
                } // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(OrderProcessing.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(OrderProcessing.class.getName()).log(Level.SEVERE, null, ex);
            }
        } // end of selectDB()
    public boolean ifExists(String userID){
        Username = userID;
        boolean empExists = false;
        try {
            //load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                //get connection to database
                    Connection con;
                    con = DriverManager.getConnection("jdbc:ucanaccess://D://Documents - Data Drive//01. School//CIST 2931 - Adv Sys Proj//Planning & Design//Not-Amazon-main//NOTAmazon Database.accdb"); 
                    {
                        //execute SQL statement
                        Statement stmt = con.createStatement();
                        ResultSet rs = stmt.executeQuery("select * from OrderProcessing where Username = '" + Username + "'" );
                        
                        empExists = rs.next();
                        
                        con.close(); // close the connection to the database
                    } // end of database connection
                } catch (SQLException ex) {
            Logger.getLogger(OrderProcessing.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(OrderProcessing.class.getName()).log(Level.SEVERE, null, ex);
        }
        return empExists;
        
    } // end of ifExists method
    
    // define setters and getters
    public int getEmpID() {
        return EmployeeID;
    }
    public void setEmpID(int ID) {
        EmployeeID = ID;
    }
    public String getFName() {
        return FirstName;
    }
    public void setFName(String fname) {
        FirstName = fname;
    }
    public String getLName() {
        return LastName;
    }
    public void setLName(String lname) {
        LastName = lname;
    }
    public String getPassword() {
        return Password;
    }
    public void setPassword(String pass) {
        Password = pass;
    }
    public String getUsername() {
        return Username;
    }
    public void setUsername(String user) {
        Username = user;
    }
}
