
package gsb.service;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Règles de gestion des médicaments.
 */
public class MedicamentService {

	public static Medicament rechercherMedicament(String unDepotLegal){
		Medicament unMedicament = null;
		try{
			if (unDepotLegal==null || unDepotLegal.trim().isEmpty()) {
				throw new Exception("Donnee obligatoire : depot legal");
			}
			unMedicament = MedicamentDao.rechercher(unDepotLegal.trim());
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unMedicament;
	}

	public static ArrayList<Medicament> retournerCollectionDesMedicaments(){
		return MedicamentDao.retournerCollectionDesMedicaments();
	}

	public static HashMap<String,Medicament> retournerDictionnaireDesMedicaments(){
		return MedicamentDao.retournerDictionnaireDesMedicaments();
	}

}
