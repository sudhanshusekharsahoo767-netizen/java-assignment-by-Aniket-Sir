package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/StudentRegServlet")
public class StudentRegServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name   = request.getParameter("name");
        String age    = request.getParameter("age");
        String course = request.getParameter("course");
        String gender = request.getParameter("gender");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><head>");
        out.println("<style>");
        out.println("body { font-family: Arial; }");
        out.println("table { border-collapse: collapse; width: 400px; }");
        out.println("th, td { border: 1px solid #aaa; padding: 10px; }");
        out.println("th { background-color: #4CAF50; color: white; }");
        out.println("tr:nth-child(even) { background-color: #f2f2f2; }");
        out.println("</style></head><body>");
        out.println("<h2>Student Registration Details</h2>");
        out.println("<table>");
        out.println("<tr><th>Field</th><th>Value</th></tr>");
        out.println("<tr><td>Name</td><td>"   + name   + "</td></tr>");
        out.println("<tr><td>Age</td><td>"    + age    + "</td></tr>");
        out.println("<tr><td>Course</td><td>" + course + "</td></tr>");
        out.println("<tr><td>Gender</td><td>" + gender + "</td></tr>");
        out.println("</table><br/>");
        out.println("<a href='index.html'>Back</a>");
        out.println("</body></html>");
    }
}