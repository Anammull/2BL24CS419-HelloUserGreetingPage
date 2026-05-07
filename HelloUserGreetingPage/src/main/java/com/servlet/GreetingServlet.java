package com.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/greet")
public class GreetingServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");

        PrintWriter out = response.getWriter();

        String fname = request.getParameter("fname");
        String lname = request.getParameter("lname");

        out.println("<html><body>");

        // Validation
        if(fname == null || lname == null ||
           fname.trim().isEmpty() ||
           lname.trim().isEmpty()) {

            out.println("<h3>Please fill all fields.</h3>");
        }
        else {

            out.println("<h2>Hello, "
                    + fname + " " + lname + "!</h2>");

            out.println("<h3>Welcome to Servlet Programming.</h3>");

            out.println("<p>Current Date and Time: "
                    + new Date()
                    + "</p>");
        }

        out.println("</body></html>");
    }
}