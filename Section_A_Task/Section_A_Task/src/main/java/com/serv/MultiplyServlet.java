package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/MultiplyServlet")
public class MultiplyServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        double num1   = Double.parseDouble(request.getParameter("num1"));
        double num2   = Double.parseDouble(request.getParameter("num2"));
        double result = num1 * num2;

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Multiplication Result</h2>");
        out.println("<p>" + num1 + " × " + num2 + " = <b>" + result + "</b></p>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}
