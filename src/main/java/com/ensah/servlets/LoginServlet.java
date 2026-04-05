package com.ensah.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        
        // Vérifier dans la base de données
        if (UserDatabase.checkUser(username, password)) {
            // Connexion réussie
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            session.setAttribute("isLoggedIn", true);
            
            // Rediriger vers la page dashboard
            response.sendRedirect("dashboard.jsp");
        } else {
            // Connexion échouée
            response.sendRedirect("login.jsp?error=true");
        }
    }
}