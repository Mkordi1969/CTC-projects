/*
 * This class is the customer business object for the Adv Sys Project. It holds customer data related to the current user account.
 * Written by Dax Hathaway
 * Last Updated: 6 September 2021
 */
package Business;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Customer {
    // declare the properties of the customer
    public String custUserID;
    String custPassword;
    int custID;
    String custFName;
    String custLName;
    String custEmail;
    String custAddress;
    String custCC;
    String custCVC;
    String custExp;
    
    // empty constructor that initializes all properties as 0 or ""
    public Customer() {
        custUserID = "";
        custPassword = "";
        custID = 0;
        custFName = "";
        custLName = "";
        custEmail = "";
        custAddress = "";
        custCC = "";
        custCVC = "";
        custExp = "";
    } // end of empty constructor
    
    // constructor which takes all properties as arguments
    public Customer(String userID, String password, int id, String fName, String lName, String email, String address, String cc, String cvc, String exp) {
        custUserID = userID;
        custPassword = password;
        custID = id;
        custFName = fName;
        custLName = lName;
        custEmail = email;
        custAddress = address;
        custCC = cc;
        custCVC = cvc;
        custExp = exp;
    } // end of contructor taking all properties
    
    // method which utilizes the select function in SQL to access the database information
    public void selectDB(String userID) {
        custUserID = userID;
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
                    ResultSet rs = stmt.executeQuery("select * from Customers where Username='" + custUserID + "'");
                    //process result set
                    while(rs.next()) {
                        custID = rs.getInt("ID"); // store the numerical ID from the database
                        custPassword = rs.getString("Password"); // store the password from the database
                        custFName = rs.getString("First Name"); // store the first name from the database
                        custLName = rs.getString("Last Name"); // store the last name from the database
                        custAddress = rs.getString("Address"); // store the address from the database
                        custEmail = rs.getString("Email"); // store the email from the database
                        custCC = rs.getString("CC#"); // store the credit card number from the database
                        custCVC = rs.getString("CVC"); // store the CVC number from the database
                        custExp = rs.getString("Expiration"); // store the expiration date from the database
                        
                        con.close(); // close the connection to the database
                    }
                } // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } // end of selectDB()
    
    public void createCustomer(int id, String userID, String password, String fName, String lName, String address, String email, String cc, String cvc, String exp) {
        custID = id;
        custUserID = userID;
        custPassword = password;
        custFName = fName;
        custLName = lName;
        custAddress = address;
        custEmail = email;
        custCC = cc;
        custCVC = cvc;
        custExp = exp;
        
        try {
            // load database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://D://Documents - Data Drive//01. School//CIST 2931 - Adv Sys Proj//Planning & Design//Not-Amazon-main//NOTAmazon-Database.accdb");
                {
                    // create sql statement
                    Statement stmt = con.createStatement();
                    // insert the data
                    stmt.executeUpdate("insert into Customers " + "values ('" + custID + "', '" + custUserID + "', '" + custPassword + "', '" + custFName + "', '" + custLName + "', '" + custAddress + "', '" + custEmail + "', '" + custCC + "', '" + custCVC + "', '" + custExp + "')");
                }
            }catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                }
        }catch (ClassNotFoundException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
    } // end of create customer method
    
    public void updateEmail(String userID, String email) {
        custUserID = userID;
        custEmail = email;
        
        try {
            // load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://D://Documents - Data Drive//01. School//CIST 2931 - Adv Sys Proj//Planning & Design//Not-Amazon-main//NOTAmazon Database.accdb");
                {
                    // execute SQL statement
                    Statement stmt = con.createStatement();
                    stmt.executeUpdate("update Customers set Email = '" + custEmail + "' where Username = '" + custUserID + "'");
                    
                    con.close(); // close the connection to the database
                }
                } catch (SQLException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
        }
    } // end of updateEmail method
    
    public void updateAddress(String userID, String address) {
        custUserID = userID;
        custAddress = address;
        
        try {
            // load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://D://Documents - Data Drive//01. School//CIST 2931 - Adv Sys Proj//Planning & Design//Not-Amazon-main//NOTAmazon Database.accdb");
                {
                    // execute SQL statement
                    Statement stmt = con.createStatement();
                    stmt.executeUpdate("update Customers set Address = '" + custAddress + "' where Username = '" + custUserID + "'");
                    
                    con.close(); // close the connection to the database
                }
                } catch (SQLException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
        }
    } // end of updateAddress method
    
    public void updateCreditCard(String userID, String cc, String cvc, String exp) {
        custUserID = userID;
        custCC = cc;
        custCVC = cvc;
        custExp = exp;
        
        try {
            // load the database driver
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            try {
                // get connection to the database
                Connection con;
                con = DriverManager.getConnection("jdbc:ucanaccess://D://Documents - Data Drive//01. School//CIST 2931 - Adv Sys Proj//Planning & Design//Not-Amazon-main//NOTAmazon Database.accdb");
                {
                    // execute SQL statement
                    Statement stmt = con.createStatement();
                    stmt.executeUpdate("update Customers set CC# = '" + custCC + "', CVC = '" + custCVC + "', Expiration = '" + custExp + "' where Username = '" + custUserID + "'");
                    
                    con.close(); // close the connection to the database
                }
                } catch (SQLException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
        }
    } // end of updateCreditCard method
    
    public boolean ifUserExists(String userID){
        custUserID = userID;
        boolean custExists = false;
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
                        ResultSet rs = stmt.executeQuery("select * from Customers where Username = '" + custUserID + "'" );
                        
                        custExists = rs.next();
                        
                        con.close(); // close the connection to the database
                    } // end of database connection
                } catch (SQLException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
        }
        return custExists;
        
    } // end of ifExists method
    
    public boolean ifEmailExists(String email){
        custEmail = email;
        boolean custExists = false;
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
                        ResultSet rs = stmt.executeQuery("select * from Customers where Email = '" + custEmail + "'" );
                        
                        custExists = rs.next();
                        
                        con.close(); // close the connection to the database
                    } // end of database connection
                } catch (SQLException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
        }
        return custExists;
        
    } // end of ifExists method
    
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
                    ResultSet rs = stmt.executeQuery("select * from Customers");
                    //process result set
                    while(rs.next()) {
                        custID = rs.getInt("ID"); // store the numerical ID from the database
                    }
                    con.close(); // close the connection to the database
                } // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        return custID += 1;
        } // end of getNextID()
    
    // define getters and setters
    public String getCustUserID() {
        return custUserID;
    }
    public void setCustUserID(String userID) {
        custUserID = userID;
    }
    public String getCustPassword() {
        return custPassword;
    }
    public void setCustPassword(String password) {
        custPassword = password;
    }
    public int getCustID() {
        return custID;
    }
    public void setCustUserID(int id) {
        custID = id;
    }
    public String getCustFName() {
        return custFName;
    }
    public void setCustFName(String fName) {
        custFName = fName;
    }
    public String getCustLName() {
        return custLName;
    }
    public void setCustLName(String lName) {
        custLName = lName;
    }
    public String getCustEmail() {
        return custEmail;
    }
    public void setCustEmail(String email) {
        custEmail = email;
    }
    public String getCustAddress() {
        return custAddress;
    }
    public void setCustAddress(String address) {
        custAddress = address;
    }
    public String getCustCC() {
        return custCC;
    }
    public void setCustCC(String cc) {
        custCC = cc;
    }
    public String getCustCVC() {
        return custCVC;
    }
    public void setCustCVC(String cvc) {
        custCVC = cvc;
    }
    public String getCustExp() {
        return custExp;
    }
    public void setCustExp(String exp) {
        custExp = exp;
    }
    //display method, prints the customer information
    public void display() {
        System.out.println("Customer Username: " + getCustUserID());
        System.out.println("Password: " + getCustPassword());
        System.out.println("Customer ID: " + getCustID());
        System.out.println("First Name: " + getCustFName());
        System.out.println("Last Name: " + getCustLName());
        System.out.println("Email: " + getCustEmail()); 
        System.out.println("Address: " + getCustAddress());
        System.out.println("Credit Card Number: " + getCustCC());
        System.out.println("CVC: " + getCustCVC() + "\tExpiration: " + getCustExp());
    } // end of display method
    // testing with the main method
    public static void main(String args[]) {
        //testing for selectDB()
        /*Customer c1 = new Customer(); //instantiates the customer object
        c1.selectDB("tcrouch1"); // selects a specific customer by username
        c1.display(); // displays the information retrieved from the database*/
        //testing for createCustomer()
        /*Customer c1 = new Customer();
        c1.createCustomer(4, "pwahley", "password", "Piper", "Whaley", "345 This Road", "pwhaley@gmail.com", "6464-4646-6464-0006", "664", "6/27");
        c1.selectDB("pwhaley");
        c1.display();*/
        // testing for getNextID()
        Customer c1 = new Customer();
        System.out.println(c1.getNextID());
    }
} // end of class
