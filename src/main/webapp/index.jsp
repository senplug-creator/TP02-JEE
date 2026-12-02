<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="fr">

<head>
    <meta charset="UTF-8">
    <title>TP02 - SUPDECO</title>

    <style>
        body {
            font-family: Arial;
            background: #f1f4f8;
            text-align: center;
            padding: 60px;
        }

        .container {
            background: white;
            padding: 40px;
            border-radius: 15px;
            max-width: 600px;
            margin: auto;
        }

        h1 {
            color: #173b70;
        }

        a {
            display: block;
            background: #173b70;
            color: white;
            padding: 15px;
            margin: 15px;
            text-decoration: none;
            border-radius: 8px;
        }

        a:hover {
            background: #285b9b;
        }
    </style>
</head>

<body>

<div class="container">

    <h1>Bienvenue sur notre application SUPDECO</h1>

    <p>Atelier N°2 : Architecture JEE et Serveur Tomcat</p>

    <a href="${pageContext.request.contextPath}/accueil">
        Accéder à AccueilServlet
    </a>

    <a href="${pageContext.request.contextPath}/info">
        Consulter les informations du serveur
    </a>

    <a href="${pageContext.request.contextPath}/hello-servlet">
        Tester HelloServlet
    </a>

</div>

</body>
</html>