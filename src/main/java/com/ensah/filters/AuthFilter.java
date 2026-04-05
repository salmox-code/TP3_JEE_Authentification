package com.ensah.filters;

import java.io.IOException;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

public class AuthFilter implements Filter {
    
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        // Initialisation du filtre (optionnel)
        System.out.println("Filtre d'authentification initialisé");
    }
    
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        
        // Convertir en objets HTTP
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;
        
        // Récupérer la session (sans en créer une si elle n'existe pas)
        HttpSession session = httpRequest.getSession(false);
        
        // Vérifier si l'utilisateur est connecté
        boolean isLoggedIn = (session != null && session.getAttribute("isLoggedIn") != null);
        
        if (isLoggedIn) {
            // L'utilisateur est connecté → on le laisse passer
            System.out.println("✅ Accès autorisé pour: " + session.getAttribute("user"));
            chain.doFilter(request, response);
        } else {
            // L'utilisateur n'est pas connecté → on le redirige vers la page de login
            System.out.println("❌ Accès refusé - Redirection vers login");
            httpResponse.sendRedirect(httpRequest.getContextPath() + "/login.jsp");
        }
    }
    
    @Override
    public void destroy() {
        // Nettoyage du filtre (optionnel)
        System.out.println("Filtre d'authentification détruit");
    }
}