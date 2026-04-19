package com.example.onsss;

import DataBaseTest.EtudiantImplementation;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.SQLException;

@WebServlet(urlPatterns = {"/Dashboard", "/dashboard", "/home"})
public class Dashboard extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {

        String requete = "select * from etudiant";
        String search = request.getParameter("search");
        if (search!=null) {
            requete+=("where nom like '%" + search + "%' or"
                    + " prenom like '%" + search + "%' or"
                    + " cin like '%" + search + "%' or"
                    + " moyenne like '%" + search + "%'");
        }
        PrintWriter out = response.getWriter();

        out.println("<html>"
                + "<title>Gestion des etudiants</title>"
                +"<body>"
                + "<form action='" + request.getContextPath() + "/home' method='get' >"
                + "<input placeholder='taper pour rechercher' type='text' name='search'>"
                +"</form>"
                + "<h2>Liste des etudiants : </h2>"
                + "<table border=2>"
                + "<tr>"
                + "<td> Cin</td>"
                + "<td> Nom</td>"
                + "<td> Prenom</td>"
                + "<td> Moyenne</td>"
                + "</tr>");


        EtudiantImplementation implementation = new EtudiantImplementation();

        ResultSet rs = implementation.selectEtudiant(requete);

        try {
            while (rs.next()) {
                int cin = rs.getInt(1);
                String nom = rs.getString(2);
                String prenom = rs.getString(3);
                Double moyenne = rs.getDouble("moyenne");
                out.println("<tr>"
                        + "<td>" +cin+"</td>"
                        + "<td>"+ nom+"</td>"
                        + "<td>"+ prenom+"</td>"
                        + "<td>"+ moyenne+"</td>"
                        + "</tr>"
                );
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        out.println("</table>"
                + "</body>"
                +"</html>");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.getWriter().append("Served at: ").append(request.getContextPath());
    }
}
 // create userdao ajouter et modifier user