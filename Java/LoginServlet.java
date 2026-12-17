
package com.sportsmeet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = new User(username, password);
        UserDAO dao = new UserDAO();

        if (dao.login(user)) {
            response.sendRedirect("WelcomeServlet");
        } else {
            out.println("<h2>Invalid Username or Password!</h2>");
            out.println("<a href='login.html'>Try Again</a>");
        }

        out.println("<hr>");
        out.println("<p>Register No: 721225ITDA55</p>");
        out.println("<p>Server Time: " + new java.util.Date() + "</p>");
    }
}

