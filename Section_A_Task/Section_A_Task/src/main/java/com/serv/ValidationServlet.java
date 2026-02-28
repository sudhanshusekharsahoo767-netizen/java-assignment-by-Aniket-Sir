package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/ValidationServlet")
public class ValidationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name  = request.getParameter("name").trim();
        String email = request.getParameter("email").trim();
        String phone = request.getParameter("phone").trim();

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Form Validation Result</h2>");

        boolean hasError = false;

        if (name.isEmpty()) {
            out.println("<p style='color:red;'><b>Error: Name field cannot be empty.</b></p>");
            hasError = true;
        }
        if (email.isEmpty()) {
            out.println("<p style='color:red;'><b>Error: Email field cannot be empty.</b></p>");
            hasError = true;
        }
        if (phone.isEmpty()) {
            out.println("<p style='color:red;'><b>Error: Phone field cannot be empty.</b></p>");
            hasError = true;
        }

        if (!hasError) {
            out.println("<p style='color:green;'><b>Form submitted successfully!</b></p>");
            out.println("<p>Name:  " + name  + "</p>");
            out.println("<p>Email: " + email + "</p>");
            out.println("<p>Phone: " + phone + "</p>");
        }

        out.println("<br/><a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}