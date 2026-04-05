package com.ensah.servlets;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/LogoutServlet")
public class LogoutServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Récupérer la session (sans en créer une nouvelle)
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            // Détruit complètement la session
            session.invalidate();
        }
        
        // Rediriger vers la page de login
        response.sendRedirect("login.jsp");
    }
}