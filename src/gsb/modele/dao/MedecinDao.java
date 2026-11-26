
package gsb.modele.dao;

import gsb.modele.Localite;
import gsb.modele.Medecin;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;



/**
 * Accès aux données de la table MEDECIN.
 *
 * Évolutions par rapport à la version fournie :
 * - requête préparée (le code n'est plus concaténé dans la requête SQL) ;
 * - les codes sont d'abord tous lus, puis la connexion est fermée avant de
 *   rechercher chaque médecin : la version fournie laissait une connexion
 *   ouverte à chaque appel de retournerCollectionDesMedecins().
 */
public class MedecinDao {

	public static Medecin rechercher(String codeMedecin){
		Medecin unMedecin=null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDECIN where CODEMED = ?", codeMedecin);
		try {
			if (reqSelection.next()) {
				String code = reqSelection.getString(1);
				String nom = reqSelection.getString(2);
				String prenom = reqSelection.getString(3);
				String adresse = reqSelection.getString(4);
				String codePostal = reqSelection.getString(5);
				String telephone = reqSelection.getString(6);
				String potentiel = reqSelection.getString(7);
				String specialite = reqSelection.getString(8);
				ConnexionMySql.fermerConnexionBd();
				Localite uneLocalite = LocaliteDao.rechercher(codePostal);
				unMedecin = new Medecin(code, nom, prenom, adresse, uneLocalite, telephone, potentiel, specialite);
			}
		}
		catch(Exception e) {
			System.out.println("erreur MedecinDao.rechercher(" + codeMedecin + ") : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return unMedecin;
	}

	/**
	 * @return la liste des codes de tous les médecins, la connexion étant refermée
	 */
	private static ArrayList<String> retournerLesCodes(){
		ArrayList<String> lesCodes = new ArrayList<String>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select CODEMED from MEDECIN order by CODEMED");
		try {
			while (reqSelection.next()) {
				lesCodes.add(reqSelection.getString(1));
			}
		}
		catch (Exception e) {
			System.out.println("erreur lecture des codes medecin : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return lesCodes;
	}

	public static ArrayList<Medecin> retournerCollectionDesMedecins(){
		ArrayList<Medecin> collectionDesMedecins = new ArrayList<Medecin>();
		for (String codeMedecin : retournerLesCodes()) {
			collectionDesMedecins.add(MedecinDao.rechercher(codeMedecin));
		}
		return collectionDesMedecins;
	}

	public static HashMap<String,Medecin> retournerDictionnaireDesMedecins(){
		HashMap<String, Medecin> diccoDesMedecins = new HashMap<String, Medecin>();
		for (String codeMedecin : retournerLesCodes()) {
			diccoDesMedecins.put(codeMedecin, MedecinDao.rechercher(codeMedecin));
		}
		return diccoDesMedecins;
	}

}
