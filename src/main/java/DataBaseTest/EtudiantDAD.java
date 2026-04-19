package DataBaseTest;

import java.sql.ResultSet;

public interface EtudiantDAD {
    int insertEtudiant (int cin, String nom, String prenom, double moyenne); // retourne 0 if false or >0 if true
    int deleteEtudiant (int cin); // retourne 0 if false or >0 if true
    int modifEtudiant (int cin, String nom, String Prenom, double moyenne);
    ResultSet selectEtudiant (String requete_selection);
    void afficheResultSet (ResultSet rs);
}
