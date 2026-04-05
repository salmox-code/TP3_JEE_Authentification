package com.ensah.servlets;

import java.util.HashMap;
import java.util.Map;

public class UserDatabase {
    
    // Base de données en mémoire
    private static Map<String, String> users = new HashMap<>();
    
    // Initialisation avec un utilisateur par défaut
    static {
        users.put("admin", "1234");
    }
    
    // Vérifier si un utilisateur existe et mot de passe correct
    public static boolean checkUser(String username, String password) {
        return users.containsKey(username) && users.get(username).equals(password);
    }
    
    // Ajouter un nouvel utilisateur
    public static boolean addUser(String username, String password) {
        if (users.containsKey(username)) {
            return false; // Utilisateur déjà existant
        }
        users.put(username, password);
        return true;
    }
    
    // Supprimer un utilisateur (optionnel)
    public static boolean removeUser(String username) {
        if (users.containsKey(username)) {
            users.remove(username);
            return true;
        }
        return false;
    }
}