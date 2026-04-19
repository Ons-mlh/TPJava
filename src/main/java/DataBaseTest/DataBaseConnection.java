package DataBaseTest;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DataBaseConnection {
    public static Connection makeConnection () {
        System.out.println("Start...");

        // Chargement drive
        try {
            Class.forName(Config.NOM_DRIVER);
            System.out.println("Driver ok ...");
        } catch (ClassNotFoundException e) {
            System.out.println(e.getMessage());
        }

        // Connexion
        Connection con = null;
        try {
            con = DriverManager.getConnection(Config.URL_DB, Config.USERNAME, Config.PASSWORD);
            System.out.println("connected ...");
        } catch (SQLException e) {
            System.out.println("erreur connexion " + e.getMessage());
        }

        return con;
    }
 }
