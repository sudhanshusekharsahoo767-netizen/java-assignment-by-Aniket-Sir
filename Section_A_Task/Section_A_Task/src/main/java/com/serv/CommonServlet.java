package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/CommonServlet")
public class CommonServlet extends HttpServlet {

    // doGet() calls the common processRequest method
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    // doPost() calls the same common processRequest method
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    // Common method that handles both GET and POST requests
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name   = request.getParameter("name");
        String method = request.getMethod();   // Returns "GET" or "POST"

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Common Servlet - processRequest()</h2>");
        out.println("<p>Hello, <b>" + name + "</b>!</p>");
        out.println("<p>This request was sent using HTTP method: "
                + "<b style='color:" + ("GET".equals(method) ? "blue" : "green") + ";'>"
                + method + "</b></p>");
        out.println("<p><i>Both doGet() and doPost() delegate to processRequest().</i></p>");
        out.println("<br/><a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}