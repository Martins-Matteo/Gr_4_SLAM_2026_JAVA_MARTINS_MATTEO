
package gsb.modele.dao;

import gsb.modele.Medicament;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * Accès aux données de la table MEDICAMENT.
 */
public class MedicamentDao {

	public static Medicament rechercher(String depotLegal){
		Medicament unMedicament = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from MEDICAMENT where MED_DEPOTLEGAL = ?", depotLegal);
		try {
			if (reqSelection.next()) {
				unMedicament = new Medicament(
						reqSelection.getString("MED_DEPOTLEGAL"),
						reqSelection.getString("MED_NOMCOMMERCIAL"),
						reqSelection.getString("MED_COMPOSITION"),
						reqSelection.getString("MED_EFFETS"),
						reqSelection.getString("MED_CONTREINDIC"),
						reqSelection.getFloat("MED_PRIXECHANTILLON"),   // vaut 0 si le prix n'est pas renseigné
						reqSelection.getString("FAM_CODE"),
						reqSelection.getString("FAM_LIBELLE"));
			}
		}
		catch(Exception e) {
			System.out.println("erreur MedicamentDao.rechercher(" + depotLegal + ") : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return unMedicament;
	}

	/**
	 * @return la liste des dépôts légaux de tous les médicaments, triés par nom commercial
	 */
	private static ArrayList<String> retournerLesCodes(){
		ArrayList<String> lesCodes = new ArrayList<String>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select MED_DEPOTLEGAL from MEDICAMENT order by MED_NOMCOMMERCIAL");
		try {
			while (reqSelection.next()) {
				lesCodes.add(reqSelection.getString(1));
			}
		}
		catch (Exception e) {
			System.out.println("erreur lecture des codes medicament : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return lesCodes;
	}

	public static ArrayList<Medicament> retournerCollectionDesMedicaments(){
		ArrayList<Medicament> collectionDesMedicaments = new ArrayList<Medicament>();
		for (String depotLegal : retournerLesCodes()) {
			collectionDesMedicaments.add(MedicamentDao.rechercher(depotLegal));
		}
		return collectionDesMedicaments;
	}

	public static HashMap<String,Medicament> retournerDictionnaireDesMedicaments(){
		HashMap<String, Medicament> diccoDesMedicaments = new HashMap<String, Medicament>();
		for (String depotLegal : retournerLesCodes()) {
			diccoDesMedicaments.put(depotLegal, MedicamentDao.rechercher(depotLegal));
		}
		return diccoDesMedicaments;
	}

}
