
package gsb.modele.dao;

import gsb.modele.Localite;

import java.sql.ResultSet;
import java.util.ArrayList;


/**
 * Accès aux données de la table LOCALITE.
 * Évolution : requêtes préparées et ajout de la collection des localités.
 */
public class LocaliteDao {

	public static Localite rechercher(String codeLocalite){
		Localite uneLocalite=null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from LOCALITE where CODEPOSTAL = ?", codeLocalite);
		try {
			if (reqSelection.next()) {
				uneLocalite = new Localite(reqSelection.getString("CODEPOSTAL"), reqSelection.getString("VILLE"));
			}
		}
		catch(Exception e) {
			System.out.println("erreur LocaliteDao.rechercher(" + codeLocalite + ") : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return uneLocalite;
	}

	public static ArrayList<Localite> retournerCollectionDesLocalites(){
		ArrayList<Localite> collectionDesLocalites = new ArrayList<Localite>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from LOCALITE order by CODEPOSTAL");
		try {
			while (reqSelection.next()) {
				collectionDesLocalites.add(new Localite(reqSelection.getString("CODEPOSTAL"), reqSelection.getString("VILLE")));
			}
		}
		catch(Exception e) {
			System.out.println("erreur retournerCollectionDesLocalites() : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return collectionDesLocalites;
	}

}
