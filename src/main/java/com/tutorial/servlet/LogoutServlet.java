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
 * LogoutServlet - Handles user logout and cookie destruction
 *
 * This servlet:
 * 1. Retrieves existing cookies from the request
 * 2. Destroys the session cookie by setting maxAge to 0
 * 3. Displays logout confirmation message
 *
 * Cookie Destruction:
 * - setMaxAge(0) destroys the cookie immediately
 * - setMaxAge(30) keeps cookie for 30 seconds
 * - setMaxAge(30 * 60) keeps cookie for 30 minutes
 * - setMaxAge(-1) makes it a session cookie (stays forever)
 *
 * URL Pattern: /LogoutServlet
 */
@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    /**
     * Default constructor
     */
    public LogoutServlet() {
        super();
    }

    /**
     * Handles GET requests - processes logout action
     *
     * Flow:
     * 1. Retrieve all cookies from the request
     * 2. Find the user cookie and set its maxAge to 0
     * 3. Add the modified cookie back to response
     * 4. Display logout confirmation
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Set content type for HTML response
        response.setContentType("text/html");

        // Create PrintWriter for output
        PrintWriter out = response.getWriter();

        // Retrieve all cookies from the request
        // getCookies() returns an array of Cookie objects
        Cookie[] cookies = request.getCookies();

        // Start HTML output
        out.println("<!DOCTYPE html>");
        out.println("<html>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Logout</title>");
        out.println("<style>");
        out.println("body { font-family: Arial, sans-serif; margin: 40px; background-color: #f5f5f5; }");
        out.println(".container { background-color: white; padding: 30px; border-radius: 8px; ");
        out.println("box-shadow: 0 2px 10px rgba(0,0,0,0.1); max-width: 400px; margin: 0 auto; text-align: center; }");
        out.println(".success { color: #4CAF50; }");
        out.println("a { display: inline-block; margin-top: 20px; padding: 12px 30px; ");
        out.println("background-color: #2196F3; color: white; text-decoration: none; border-radius: 4px; }");
        out.println("a:hover { background-color: #1976D2; }");
        out.println("</style>");
        out.println("</head>");
        out.println("<body>");
        out.println("<div class='container'>");

        // Check if cookies exist
        if (cookies != null && cookies.length > 0) {
            // Iterate through cookies to find the user cookie
            for (Cookie cookie : cookies) {
                if (cookie.getName().equals("user")) {
                    // Destroy the cookie by setting maxAge to 0
                    // This tells the browser to delete the cookie immediately
                    cookie.setMaxAge(0);

                    // IMPORTANT: Must add the modified cookie back to the response
                    // This updates the cookie on the client side
                    response.addCookie(cookie);

                    break;
                }
            }
        }

        // Display logout confirmation message
        out.println("<h2 class='success'>You have been successfully logged out</h2>");
        out.println("<p>Your session cookie has been destroyed.</p>");
        out.println("<a href='login.html'>Login Again</a>");

        out.println("</div>");
        out.println("</body>");
        out.println("</html>");
    }

    /**
     * Handles POST requests - delegates to doGet
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}
