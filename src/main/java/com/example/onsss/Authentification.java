package com.example.onsss;

import java.io.*;

import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

@WebServlet(urlPatterns = {"/Authentification", "/Auth", "/auth"})
public class Authentification extends HttpServlet {
    public Authentification() {
    }

    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        PrintWriter out = response.getWriter();
        out.println("<html>"
                + "<head><title>Welcome</title></head>"
                + "<body>"
                + "<h1>Authentification</h1>"
                + "<form action='" + request.getContextPath() + "/auth' method='post'>"
                + "<input placeholder='email' type='email' name='email'>"
                + "<input placeholder='password' type='password' name='password'><br/>"
                + "<button type='submit'>Sign in</button><br/><br/>"
                + "<a>create new account</a>" // add a page create user contaning a form
                + "</form>"
                + "</body>"
                + "</html>");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        if ("test@gmail.com".equalsIgnoreCase(email) && "111".equals(password)) { // link with db
            response.sendRedirect(request.getContextPath() + "/home");
        } else {
            response.getWriter().print("<script>alert('Verifier les informations')</script>");
            doGet(request, response);
        }
    }
}