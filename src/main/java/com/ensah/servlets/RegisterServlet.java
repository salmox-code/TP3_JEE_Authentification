package com.ensah.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/RegisterServlet")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirm_password");
        
        // Vérifier que les mots de passe correspondent
        if (!password.equals(confirmPassword)) {
            response.sendRedirect("register.jsp?error=password_mismatch");
            return;
        }
        
        // Vérifier que le mot de passe est assez long (au moins 4 caractères)
        if (password.length() < 4) {
            response.sendRedirect("register.jsp?error=password_short");
            return;
        }
        
        // Vérifier que le nom d'utilisateur n'est pas vide
        if (username == null || username.trim().isEmpty()) {
            response.sendRedirect("register.jsp?error=empty_username");
            return;
        }
        
        // Ajouter l'utilisateur
        boolean added = UserDatabase.addUser(username, password);
        
        if (added) {
            // Inscription réussie - connecter automatiquement
            HttpSession session = request.getSession();
            session.setAttribute("user", username);
            session.setAttribute("isLoggedIn", true);
            response.sendRedirect("dashboard.jsp");
        } else {
            // Utilisateur déjà existant
            response.sendRedirect("register.jsp?error=user_exists");
        }
    }
}