package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/RectAreaServlet")
public class RectAreaServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double length  = Double.parseDouble(request.getParameter("length"));
        double breadth = Double.parseDouble(request.getParameter("breadth"));
        double area    = length * breadth;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Rectangle Area Result</h2>");
        out.println("<p>Length  : " + length  + "</p>");
        out.println("<p>Breadth : " + breadth + "</p>");
        out.println("<hr/>");
        out.println("<p><b>Area = Length × Breadth = " + length + " × " + breadth + " = " + area + " sq. units</b></p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}
