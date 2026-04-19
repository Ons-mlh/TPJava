package DataBaseTest;

import java.sql.*;

public class EtudiantImplementation implements EtudiantDAD{
    Connection con;

    public EtudiantImplementation() {
        con = DataBaseConnection.makeConnection();
    }
    @Override
    public int insertEtudiant(int cin, String nom, String prenom, double moyenne) {
        String requete_insertion =
                "INSERT INTO Etudiant VALUES (" +
                        cin + ",'" +
                        nom + "','" +
                        prenom + "'," +
                        moyenne + ")";
        if ( con!= null) {
            Statement st = null;

            try {
                st = con.createStatement();
                int a = st.executeUpdate(requete_insertion);
                if (a > 0) {
                    System.out.println("Done, inserted !");
                    return a;
                }
            } catch (SQLException e) {
                System.out.println("Erreur d'insertion " + e.getMessage());
            }
        }
        return 0;
    }

    @Override
    public int deleteEtudiant(int cin) {
        String requete_suppression = "DELETE FROM `etudiant` WHERE `Cin` = " + cin;

        if (con != null) {
            Statement st = null;

            try {
                st = con.createStatement();
                int a = st.executeUpdate(requete_suppression);

                if (a > 0) {
                    System.out.println("deleted !");
                    return a;
                }

            } catch (SQLException e) {
                System.out.println("Erreur de suppression " + e.getMessage());
            }
        }
        return 0;
    }

    @Override
    public int modifEtudiant(int cin, String nom, String prenom, double moyenne) {
        String requete_modif = "UPDATE `etudiant` SET " + "`Nom` = '" + nom + "', " + "`Prenom` = '" + prenom + "', " + "`Moyenne` = " + moyenne + " WHERE `Cin` = " + cin;
        if (con != null) {
            Statement st = null;

            try {
                st = con.createStatement();
                int a = st.executeUpdate(requete_modif);

                if (a > 0) {
                    System.out.println("Done, updated !");
                    return a;
                }

            } catch (SQLException e) {
                System.out.println("Erreur de modification " + e.getMessage());
            }
        }
        return 0;
    }

    @Override
    public ResultSet selectEtudiant(String requete_selection) {
        if ( con!= null) {
            Statement st = null;

            try {
                st = con.createStatement();
                ResultSet rs = st.executeQuery(requete_selection);
                return rs;
            } catch (SQLException e) {
                System.out.println("Erreur de selection " + e.getMessage());
            }
        }
        return null;
    }

    @Override
    public void afficheResultSet(ResultSet rs) {
        try {
            ResultSetMetaData rsmd = rs.getMetaData();
            int nbcol = rsmd.getColumnCount();
            for ( int i=0 ; i < nbcol ; i ++ ) {
                System.out.println(rsmd.getCatalogName(i+1));
            }
            while (rs.next()) {
                for ( int i=0 ; i < nbcol ; i ++ ) {
                    System.out.print(rs.getObject(i+1) +"\t\t");
                }
                System.out.println();
            }
        } catch (SQLException e) {
            System.out.println("Erreur de selection " + e.getMessage());
        }
    }
}
