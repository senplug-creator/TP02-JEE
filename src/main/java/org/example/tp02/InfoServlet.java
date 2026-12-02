package org.example.tp02;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

public class InfoServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
            throws IOException {

        response.setContentType("text/html;charset=UTF-8");

        PrintWriter out = response.getWriter();

        out.println("<!DOCTYPE html>");
        out.println("<html lang='fr'>");
        out.println("<head>");
        out.println("<meta charset='UTF-8'>");
        out.println("<title>Informations serveur</title>");

        out.println("<style>");
        out.println("body { font-family: Arial; background: #f1f4f8; text-align: center; padding: 50px; }");
        out.println(".container { background: white; padding: 40px; border-radius: 15px; max-width: 650px; margin: auto; }");
        out.println("h1 { color: #173b70; }");
        out.println("p { font-size: 18px; }");
        out.println("</style>");

        out.println("</head>");
        out.println("<body>");

        out.println("<div class='container'>");

        out.println("<h1>Informations du serveur</h1>");

        out.println("<p><strong>Serveur :</strong> "
                + getServletContext().getServerInfo() + "</p>");

        out.println("<p><strong>Version Java :</strong> "
                + System.getProperty("java.version") + "</p>");

        out.println("<p><strong>Système d'exploitation :</strong> "
                + System.getProperty("os.name") + "</p>");

        out.println("<p><strong>Architecture :</strong> "
                + System.getProperty("os.arch") + "</p>");

        out.println("<br>");

        out.println("<a href='" + request.getContextPath()
                + "/index.jsp'>Retour à l'accueil</a>");

        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}