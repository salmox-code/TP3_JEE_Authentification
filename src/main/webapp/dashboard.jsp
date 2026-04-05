<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Tableau de bord</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            max-width: 600px;
            margin: 50px auto;
            padding: 20px;
            background-color: #f5f5f5;
        }
        .container {
            background: white;
            padding: 30px;
            border-radius: 10px;
            box-shadow: 0 0 10px rgba(0,0,0,0.1);
        }
        h1 {
            color: #28a745;
        }
        .menu {
            margin-top: 20px;
        }
        .menu a {
            display: inline-block;
            margin-right: 15px;
            padding: 10px 15px;
            background-color: #007bff;
            color: white;
            text-decoration: none;
            border-radius: 4px;
        }
        .logout {
            background-color: #dc3545;
        }
        .info {
            background-color: #e9ecef;
            padding: 15px;
            border-radius: 5px;
            margin-top: 20px;
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>✅ Bienvenue, <%= session.getAttribute("user") %> !</h1>
        
        <div class="menu">
            <a href="profile.jsp">Mon profil</a>
            <a href="logout.jsp" class="logout">Se déconnecter</a>
        </div>
        
        <div class="info">
            <h3>Informations :</h3>
            <p>Vous êtes connecté et pouvez accéder à toutes les pages protégées.</p>
            <p>Le filtre d'authentification vous protège !</p>
        </div>
    </div>
</body>
</html>