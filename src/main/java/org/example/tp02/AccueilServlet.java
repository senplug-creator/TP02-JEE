package org.example.tp02;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class AccueilServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        LocalDateTime maintenant = LocalDateTime.now();

        DateTimeFormatter format =
                DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

        String dateHeure = maintenant.format(format);

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='fr'>");

        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Accueil SUPDECO</title>");

        out.println("<style>");
        out.println("body { font-family: Arial; background: #f1f4f8; text-align: center; padding: 50px; }");
        out.println(".container { background: white; padding: 40px; border-radius: 15px; max-width: 600px; margin: auto; }");
        out.println("h1 { color: #173b70; }");
        out.println("p { font-size: 18px; }");
        out.println("img { width: 180px; }");
        out.println("</style>");

        out.println("</head>");

        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<img src='" + request.getContextPath()
                + "/images/logo-supdeco.png' alt='Logo SUPDECO'>");

        out.println("<h1>Bienvenue à SUPDECO</h1>");

        out.println("<p><strong>Nom et prénom :</strong> Gomis Joseph</p>");

        out.println("<p><strong>Date et heure :</strong> "
                + dateHeure + "</p>");

        out.println("<br>");

        out.println("<a href='" + request.getContextPath()
                + "/index.jsp'>Retour à la page d'accueil</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}