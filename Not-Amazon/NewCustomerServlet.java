/*
 * This servlet is to allow customers to make a new account on Not-Amazon
 * Written by Dax Hathaway
 * Last Updated: 6 September 2021
 */
package Business;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name = "NewCustomerServlet", urlPatterns = {"/NewCustomerServlet"})
public class NewCustomerServlet extends HttpServlet {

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
        try (PrintWriter out = response.getWriter()) {
            // create variables to store all of the data from the registration form
            String username = request.getParameter("username");
            String password = request.getParameter("password");
            String fName = request.getParameter("firstName");
            String lName = request.getParameter("lastName");
            String address = request.getParameter("address");
            String email = request.getParameter("email");
            String cc = request.getParameter("creditCard");
            String cvc = request.getParameter("cvc");
            String exp = request.getParameter("expiration");
            
            // create an instance of the customer object
            Customer c1;
            c1 = new Customer();
            
            // create a variable to store the results of the ifUserExists method, and ifEmailExists method
            boolean userExists = c1.ifUserExists(username);
            boolean emailExists = c1.ifEmailExists(email);
            
            // check if the username exists in the database
            if(userExists) {
                RequestDispatcher rd = request.getRequestDispatcher("/RegistrationError.jsp");
                rd.forward(request, response);
            } // end of username check
            else if(emailExists) {
                RequestDispatcher rd = request.getRequestDispatcher("/RegistrationError.jsp");
                rd.forward(request, response);
            } // end of email check
            else {
                int id = c1.getNextID();
                c1.createCustomer(id, username, password, fName, lName, address, email, cc, cvc, exp);
                request.setAttribute("c1", c1); // sets attributes for the customer object for use on the Customer Portal
                RequestDispatcher rd = request.getRequestDispatcher("/CustomerPortal.jsp"); // forwarding to customer portal
                rd.forward(request, response);
            }
            
            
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
