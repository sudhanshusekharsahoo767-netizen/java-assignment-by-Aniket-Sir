package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/EmployeeServlet")
public class EmployeeServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name       = request.getParameter("name");
        String salary     = request.getParameter("salary");
        String department = request.getParameter("department");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head>");
        out.println("<style>");
        out.println("body { font-family: Arial; }");
        out.println("table { border-collapse: collapse; width: 450px; }");
        out.println("th, td { border: 1px solid #aaa; padding: 10px 16px; }");
        out.println("th { background-color: #2196F3; color: white; text-align: left; }");
        out.println("tr:nth-child(even) { background-color: #f0f0f0; }");
        out.println("</style></head><body>");
        out.println("<h2>Employee Registration Details</h2>");
        out.println("<table>");
        out.println("<tr><th>Field</th><th>Value</th></tr>");
        out.println("<tr><td>Name</td><td>"         + name       + "</td></tr>");
        out.println("<tr><td>Salary (₹)</td><td>"   + salary     + "</td></tr>");
        out.println("<tr><td>Department</td><td>"   + department + "</td></tr>");
        out.println("</table><br/>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}
