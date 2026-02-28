package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/HobbiesServlet")
public class HobbiesServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // getParameterValues() retrieves all checked checkboxes with same name
        String[] hobbies = request.getParameterValues("hobbies");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Your Selected Hobbies</h2>");

        if (hobbies != null && hobbies.length > 0) {
            out.println("<ul>");
            for (String hobby : hobbies) {
                out.println("<li>" + hobby + "</li>");
            }
            out.println("</ul>");
            out.println("<p>Total hobbies selected: <b>" + hobbies.length + "</b></p>");
        } else {
            out.println("<p style='color:red;'>No hobbies selected.</p>");
        }

        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}
