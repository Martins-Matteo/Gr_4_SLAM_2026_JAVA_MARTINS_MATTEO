
package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Visiteur;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Accès aux données de la table VISITEUR.
 */
public class VisiteurDao {

	public static Visiteur rechercher(String matricule){
		Visiteur unVisiteur = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITEUR where MATRICULE = ?", matricule);
		try {
			if (reqSelection.next()) {
				String mat = reqSelection.getString("MATRICULE");
				String nom = reqSelection.getString("NOM");
				String prenom = reqSelection.getString("PRENOM");
				String login = reqSelection.getString("LOGIN");
				String mdp = reqSelection.getString("MDP");
				String adresse = reqSelection.getString("ADRESSE");
				String codePostal = reqSelection.getString("CODEPOSTAL");
				String telephone = reqSelection.getString("TELEPHONE");
				String dateEntree = reqSelection.getString("DATEENTREE");
				int prime = reqSelection.getInt("PRIME");
				String codeUnite = reqSelection.getString("CODEUNIT");
				String nomUnite = reqSelection.getString("NOMUNIT");
				ConnexionMySql.fermerConnexionBd();
				// la base stocke une date et une heure : on ne garde que la date (AAAA-MM-JJ)
				if (dateEntree != null && dateEntree.length() > 10) {
					dateEntree = dateEntree.substring(0, 10);
				}
				Localite uneLocalite = LocaliteDao.rechercher(codePostal);
				unVisiteur = new Visiteur(mat, nom, prenom, login, mdp, adresse, uneLocalite,
						telephone, dateEntree, prime, codeUnite, nomUnite);
			}
		}
		catch(Exception e) {
			System.out.println("erreur VisiteurDao.rechercher(" + matricule + ") : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return unVisiteur;
	}

	/**
	 * @return la liste des matricules de tous les visiteurs, triés par nom
	 */
	private static ArrayList<String> retournerLesMatricules(){
		ArrayList<String> lesMatricules = new ArrayList<String>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MATRICULE from VISITEUR order by NOM, PRENOM");
		try {
			while (reqSelection.next()) {
				lesMatricules.add(reqSelection.getString(1));
			}
		}
		catch (Exception e) {
			System.out.println("erreur lecture des matricules : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return lesMatricules;
	}

	public static ArrayList<Visiteur> retournerCollectionDesVisiteurs(){
		ArrayList<Visiteur> collectionDesVisiteurs = new ArrayList<Visiteur>();
		for (String matricule : retournerLesMatricules()) {
			collectionDesVisiteurs.add(VisiteurDao.rechercher(matricule));
		}
		return collectionDesVisiteurs;
	}

	public static HashMap<String,Visiteur> retournerDictionnaireDesVisiteurs(){
		HashMap<String, Visiteur> diccoDesVisiteurs = new HashMap<String, Visiteur>();
		for (String matricule : retournerLesMatricules()) {
			diccoDesVisiteurs.put(matricule, VisiteurDao.rechercher(matricule));
		}
		return diccoDesVisiteurs;
	}

}
