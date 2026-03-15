/*
 * This class is the Book Business Object. It holds data related to Books in stock.
 * Written by Dax Hathaway
 * Last Updated: 29 August 2021
 */
package Business;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Book {
    // declare the properties of the Book
    int bookID;
    String bookTitle;
    String bookAuthor;
    String bookISBN;
    String bookDesc;
    
    // empty constructor that initializes all properties as "" or 0
    public Book() {
        bookID = 0;
        bookTitle = "";
        bookAuthor = "";
        bookISBN = "";
        bookDesc = "";
    } // end of empty constructor
    
    // constructor which takes all properties as arguments
    public Book(int id, String title, String author, String isbn, String description) {
        bookID = id;
        bookTitle = title;
        bookAuthor = author;
        bookISBN = isbn;
        bookDesc = description;
    } // end of constructor
    
    //method which utilizes the select function in SQL to access the database from the object 
     public void selectByTitle(String title) {
        bookTitle = title;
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
                    ResultSet rs = stmt.executeQuery("select * from Books where Title='" + bookTitle + "'");
                    //process result set
                    while(rs.next()) {
                        bookID = rs.getInt("ID"); // store the numerical ID from the database
                        bookAuthor = rs.getString("Author"); // store the author name from the database
                        bookISBN = rs.getString("ISBN"); // store the isbn from the database
                        bookDesc = rs.getString("Description"); // store the book description from the database
                        
                        con.close(); // close the connection to the database
                    }
                } // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } // end of selectByTitle()
     //method which utilizes the select function in SQL to access the database from the object 
     public void selectByAuthor(String author) {
        bookAuthor = author;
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
                    ResultSet rs = stmt.executeQuery("select * from Books where Author='" + bookAuthor + "'");
                    //process result set
                    while(rs.next()) {
                        bookID = rs.getInt("ID"); // store the numerical ID from the database
                        bookTitle = rs.getString("Title"); // store the author name from the database
                        bookISBN = rs.getString("ISBN"); // store the isbn from the database
                        bookDesc = rs.getString("Description"); // store the book description from the database
                        
                        con.close(); // close the connection to the database
                    }
                } // end of database connection
                } catch (SQLException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
                }
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(Customer.class.getName()).log(Level.SEVERE, null, ex);
            }
        } // end of selectByAuthor()
     
     // define getters and setters for all properties
     public int getBookID(){
         return bookID;
     }
     public void setBookID(int id) {
         bookID = id;
     }
     public String getTitle() {
         return bookTitle;
     }
     public void setTitle(String title) {
         bookTitle = title;
     }
     public String getAuthor() {
         return bookAuthor;
     }
     public void setAuthor(String author) {
         bookAuthor = author;
     }
     public String getISBN() {
         return bookISBN;
     }
     public void setISBN(String isbn) {
         bookISBN = isbn;
     }
     public String getDescription() {
         return bookDesc;
     }
     public void setDescription(String description) {
         bookDesc = description;
     }
     
     // display method, prints the customer information
    public void display() {
        System.out.println("Book ID: " + getBookID());
        System.out.println("Title: " + getTitle());
        System.out.println("Author: " + getAuthor());
        System.out.println("ISBN: " + getISBN());
        System.out.println("Description: " + getDescription());
    } // end of display method
    
    // testing with the main method
    public static void main(String args[]) {
        Book b1 = new Book();
        b1.selectByTitle("Everlost");
        b1.display();
        b1.selectByAuthor("Joseph Fink");
        b1.display();
    }
} // end of class
