package sn.isep.isepcash;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class ConnexionBD {
    private static Connection connexion = null;

    public static Connection getConnexion() {
        if (connexion != null) {
            return connexion;
        }
        try {
            Properties props = new Properties();
            InputStream in = ConnexionBD.class.getClassLoader().getResourceAsStream("db.properties");
            props.load(in);

            String url = props.getProperty("db.url");
            String user = props.getProperty("db.user");
            String password = props.getProperty("db.password");
            String driver = props.getProperty("db.driver");

            Class.forName(driver);
            connexion = DriverManager.getConnection(url, user, password);
            System.out.println("Connexion reussie !");
        } catch (Exception e) {
            System.out.println("Erreur connexion : " + e.getMessage());
            e.printStackTrace();
        }
        return connexion;
    }

    public static void fermer() {
        try {
            if (connexion != null && !connexion.isClosed()) {
                connexion.close();
            }
        } catch (Exception e) {
            System.out.println("Erreur fermeture : " + e.getMessage());
        }
    }
}