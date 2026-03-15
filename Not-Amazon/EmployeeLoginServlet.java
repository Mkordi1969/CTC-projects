/*
 * This is the Employee Login Servlet
 * Written by Dax Hathaway
 * Last Updated: 30 August 2021
 */
package Business;

import java.io.IOException;
import java.io.PrintWriter;
import static java.lang.System.out;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author dlhat
 */
@WebServlet(name = "EmployeeLoginServlet", urlPatterns = {"/EmployeeLoginServlet"})
public class EmployeeLoginServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        String userID; // variable to hold the entered user id
        String pass; // variable to hold the entered user password
        try (PrintWriter out = response.getWriter()) {
            userID = request.getParameter("username");
            pass = request.getParameter("password");
            
            OrderProcessing e1; // instantiates the customer object
            e1 = new OrderProcessing();
            e1.selectDB(userID); // uses selectDB() from the customer object to access the database
            
            boolean empExists = e1.ifExists(userID);
            
            if (empExists == true) { // checks if username is in the database
                String dbpass = e1.getPassword(); // uses database to retrieve the correct password
                
                if (pass.equals(dbpass)) { // checks if entered password is in the database
                    request.setAttribute("e1", e1); // sets attributes for the employee object for use on the employee Portal
                    RequestDispatcher rd = request.getRequestDispatcher("/EmployeePortal.jsp"); // forwarding to employee portal
                    rd.forward(request, response);
                }
                else {
                    RequestDispatcher rd = request.getRequestDispatcher("/EmployeeLoginError.js");
                    rd.forward(request, response); // forwaring to error page
                }
            }
            else {
                    RequestDispatcher rd = request.getRequestDispatcher("/EmployeeLoginError.js");
                    rd.forward(request, response); // forwaring to error page
            }
        }
        finally {
            out.close();
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}
