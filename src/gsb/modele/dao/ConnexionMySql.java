package gsb.modele.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

/**
 * Accès à la base de données GSB.
 *
 * Évolution par rapport à la version fournie : les requêtes sont désormais
 * exécutées en requêtes préparées (PreparedStatement). Les valeurs ne sont
 * plus concaténées dans la chaîne SQL mais passées en paramètres, ce qui
 * protège l'application contre les injections SQL.
 *
 * Exemple : ConnexionMySql.execReqSelection("select * from MEDECIN where CODEMED = ?", "m001");
 * Les appels sans paramètre restent possibles : ConnexionMySql.execReqSelection("select * from LOCALITE");
 */
public class ConnexionMySql { // DAO = Data Access Object

	// paramètres de connexion : la base GSB est sur le serveur LAMP (VM Debian VirtualBox).
	// La VM est en NAT : VirtualBox redirige le port 3307 du poste vers le port 3306 (MariaDB) de la VM.
	// Pour revenir à la base locale de WAMP : "jdbc:mysql://localhost:3306/GSB", "root", "".
	// (nom de base en majuscules, comme dans GSB.sql : un serveur Linux distingue gsb et GSB)
	private static final String URL  = "jdbc:mysql://127.0.0.1:3307/GSB";
	private static final String USER = "gsb_java";
	private static final String MDP  = "GsbJava2026";

	static Connection cnx;

	public ConnexionMySql(){
		cnx = null;
	}

	/**
	 * methode qui permet la connexion a la base de données
	 * le fait que la methode soit static permet d'eviter d'instancier dans une classe un objet ConnexionMySql
	 * pour utiliser cette methode ecrire : ConnexionMySql.connecterBd()
	 */
	public static void connecterBd(){
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			cnx = DriverManager.getConnection(URL, USER, MDP);
		}
		// si la connexion echoue un message d'erreur est affiche
		catch(Exception e) {
			System.out.println("Echec lors de la connexion : " + e.getMessage());
		}
	}

	/**
	 * Associe chaque paramètre à un point d'interrogation de la requête préparée,
	 * dans l'ordre (le premier paramètre remplace le premier ?, etc.).
	 */
	private static PreparedStatement preparer(String laRequete, Object... lesParametres) throws Exception {
		PreparedStatement requete = cnx.prepareStatement(laRequete);
		for (int i = 0; i < lesParametres.length; i++) {
			requete.setObject(i + 1, lesParametres[i]);
		}
		return requete;
	}

	/**
	 * @param laRequete requête SQL de type SELECT, avec un ? pour chaque valeur variable
	 * @param lesParametres valeurs à placer à la place des ?, dans l'ordre
	 * @return un curseur qui contient les lignes obtenues lors de l'execution de la requete, null sinon
	 */
	public static ResultSet execReqSelection(String laRequete, Object... lesParametres){
		connecterBd();
		ResultSet resultatReq = null;
		try {
			resultatReq = preparer(laRequete, lesParametres).executeQuery();
		}
		catch(Exception e) {
			System.out.println("Erreur requete : " + laRequete + " -> " + e.getMessage());
		}
		return resultatReq;
	}

	/**
	 * @param laRequete requête SQL de type INSERT, UPDATE ou DELETE, avec un ? pour chaque valeur variable
	 * @param lesParametres valeurs à placer à la place des ?, dans l'ordre
	 * @return le nombre de lignes mises à jour (0 si la mise à jour a échoué)
	 */
	public static int execReqMaj(String laRequete, Object... lesParametres){
		connecterBd();
		int nbMaj = 0;
		try {
			PreparedStatement requete = preparer(laRequete, lesParametres);
			nbMaj = requete.executeUpdate();
			requete.close();
		}
		catch (Exception er) {
			System.out.println("echec requete : " + laRequete + " -> " + er.getMessage());
		}
		fermerConnexionBd();
		return nbMaj;
	}

	/**
	 * attention : tant que la connexion n'est pas fermee,
	 * les MAJ ne sont pas effectives, on reste en mode deconnecte
	 * pour utiliser cette methode ecrire : ConnexionMySql.fermerConnexionBd()
	 */
	public static void fermerConnexionBd(){
		try { if (cnx != null) cnx.close(); }
		catch(Exception e) {  System.out.println("Erreur sur fermeture connexion");  }
	}

}
