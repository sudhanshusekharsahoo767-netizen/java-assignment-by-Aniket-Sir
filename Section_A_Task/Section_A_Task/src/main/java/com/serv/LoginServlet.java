package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Login Result</h2>");

        // Simple validation: admin / admin123
        if ("admin".equals(username) && "admin123".equals(password)) {
            out.println("<p style='color:green;'><b>Login Successful! Welcome, " + username + "</b></p>");
        } else if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            out.println("<p style='color:red;'><b>Error: Username and Password cannot be empty.</b></p>");
        } else {
            out.println("<p style='color:red;'><b>Invalid Username or Password. Please try again.</b></p>");
        }

        out.println("<a href='index.html'>Back to Login</a>");
        out.println("</body></html>");
    }
}