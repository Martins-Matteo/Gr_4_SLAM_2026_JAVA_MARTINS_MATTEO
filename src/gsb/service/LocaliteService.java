
package gsb.service;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;
import gsb.utils.ValidationUtils;

import java.util.ArrayList;

/**
 * Règles de gestion des localités.
 */
public class LocaliteService {

	public static Localite rechercherLocalite(String unCodePostal){
		Localite uneLocalite = null;
		try{
			if (unCodePostal==null || !ValidationUtils.isCodePostalValide(unCodePostal)) {
				throw new Exception("Le code postal doit comporter 5 chiffres");
			}
			uneLocalite = LocaliteDao.rechercher(unCodePostal);
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return uneLocalite;
	}

	public static ArrayList<Localite> retournerCollectionDesLocalites(){
		return LocaliteDao.retournerCollectionDesLocalites();
	}

}
