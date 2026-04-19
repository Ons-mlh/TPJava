package DataBaseTest;

import java.sql.*;

public class Test {
    public static void main(String[] args) {
        System.out.println("Start...");

        EtudiantImplementation implementation = new EtudiantImplementation();
        implementation.insertEtudiant(104,"Ons", "Mlh",15.2);
    }

}
