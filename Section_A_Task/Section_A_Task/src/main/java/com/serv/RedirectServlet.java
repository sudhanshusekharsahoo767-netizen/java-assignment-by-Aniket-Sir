package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/RedirectServlet")
public class RedirectServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name  = request.getParameter("name").trim();
        String email = request.getParameter("email").trim();

        if (!name.isEmpty() && !email.isEmpty()) {
            // Redirect to success.html on successful submission
            response.sendRedirect("success.html");
        } else {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.println("<html><body>");
            out.println("<p style='color:red;'><b>Error: All fields are required.</b></p>");
            out.println("<a href='index.html'>Back</a>");
            out.println("</body></html>");
        }
    }
}