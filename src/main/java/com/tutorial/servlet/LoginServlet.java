package com.tutorial.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 * LoginServlet - Handles user authentication and cookie creation
 *
 * This servlet:
 * 1. Receives login credentials via POST
 * 2. Validates username and password
 * 3. Creates a cookie for session tracking on successful login
 * 4. Displays appropriate message and logout button
 *
 * URL Pattern: /LoginServlet
 */
@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Default constructor
     */
    public LoginServlet() {
        super();
    }

    /**
     * Handles GET requests - redirects to login page
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("login.html");
    }

    /**
     * Handles POST requests - processes login form submission
     *
     * Flow:
     * 1. Retrieve username and password parameters
     * 2. Validate credentials (hardcoded: admin/admin)
     * 3. If valid: create cookie, show welcome message with logout button
     * 4. If invalid: show error message
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set content type for HTML response
        response.setContentType("text/html");

        // Create PrintWriter for output
        PrintWriter out = response.getWriter();

        // Retrieve parameters from the login form
        String userId = request.getParameter("uname");
        String password = request.getParameter("pass");

        // Start HTML output
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Login Result</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; background-color: #f5f5f5; }");
        out.println(".container { background-color: white; padding: 30px; border-radius: 8px; ");
        out.println("box-shadow: 0 2px 10px rgba(0,0,0,0.1); max-width: 400px; margin: 0 auto; text-align: center; }");
        out.println(".success { color: #4CAF50; }");
        out.println(".error { color: #f44336; }");
        out.println("input[type='submit'] { background-color: #f44336; color: white; padding: 12px 30px; ");
        out.println("border: none; border-radius: 4px; cursor: pointer; font-size: 16px; margin-top: 20px; }");
        out.println("input[type='submit']:hover { background-color: #d32f2f; }");
        out.println("a { color: #2196F3; text-decoration: none; }");
        out.println("a:hover { text-decoration: underline; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");

        // Validate credentials
        // Note: In production, credentials should be fetched from a database
        // This is hardcoded for demonstration purposes
        if (userId.equals("admin") && password.equals("admin")) {

            // Create a cookie for session tracking
            // Cookie constructor takes name-value pair
            Cookie cook = new Cookie("user", userId);

            // Add the cookie to the response
            // This sends the cookie to the client browser
            response.addCookie(cook);

            // Display success message with username
            out.println("<h2 class='success'>Welcome " + userId + "!</h2>");
            out.println("<p>You have been successfully logged in.</p>");
            out.println("<p>A session cookie has been created.</p>");

            // Create logout form with button
            out.println("<form action='LogoutServlet' method='get'>");
            out.println("<input type='submit' value='Logout'>");
            out.println("</form>");

        } else {
            // Invalid credentials
            out.println("<h2 class='error'>Invalid User</h2>");
            out.println("<p>The username or password you entered is incorrect.</p>");
            out.println("<p><a href='login.html'>Try again</a></p>");
        }

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }
}
