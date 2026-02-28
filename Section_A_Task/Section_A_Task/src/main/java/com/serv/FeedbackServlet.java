package com.serv;
import java.io.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;

@WebServlet("/FeedbackServlet")
public class FeedbackServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String name     = request.getParameter("name");
        String comments = request.getParameter("comments");

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html><body>");
        out.println("<h2>Thank You for Your Feedback!</h2>");
        out.println("<p>Dear <b>" + name + "</b>, we have received your feedback:</p>");
        out.println("<blockquote style='border-left:4px solid #4CAF50; padding-left:10px; color:#555;'>");
        out.println(comments);
        out.println("</blockquote>");
        out.println("<p>We will get back to you shortly.</p>");
        out.println("<a href='index.html'>Submit Another</a>");
        out.println("</body></html>");
    }
}
