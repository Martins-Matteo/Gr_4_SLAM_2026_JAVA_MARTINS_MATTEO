
package gsb.service;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * Règles de gestion des visiteurs médicaux.
 */
public class VisiteurService {

	public static Visiteur rechercherVisiteur(String unMatricule){
		Visiteur unVisiteur = null;
		try{
			if (unMatricule==null || unMatricule.trim().isEmpty()) {
				throw new Exception("Donnee obligatoire : matricule");
			}
			unVisiteur = VisiteurDao.rechercher(unMatricule.trim());
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return unVisiteur;
	}

	public static ArrayList<Visiteur> retournerCollectionDesVisiteurs(){
		return VisiteurDao.retournerCollectionDesVisiteurs();
	}

	public static HashMap<String,Visiteur> retournerDictionnaireDesVisiteurs(){
		return VisiteurDao.retournerDictionnaireDesVisiteurs();
	}

}
