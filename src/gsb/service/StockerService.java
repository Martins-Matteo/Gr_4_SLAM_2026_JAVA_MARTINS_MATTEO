
package gsb.service;

import gsb.modele.Medicament;
import gsb.modele.Stocker;
import gsb.modele.Visiteur;
import gsb.modele.dao.StockerDao;
import gsb.utils.ValidationUtils;

import java.util.ArrayList;

/**
 * Règles de gestion du stock d'échantillons des visiteurs.
 */
public class StockerService {

	/**
	 * @return le stock d'échantillons du visiteur (liste vide s'il n'en a aucun ou si le matricule est inconnu)
	 */
	public static ArrayList<Stocker> retournerStocksDUnVisiteur(String unMatricule){
		ArrayList<Stocker> lesStocks = new ArrayList<Stocker>();
		try{
			if (VisiteurService.rechercherVisiteur(unMatricule) == null) {
				throw new Exception("Matricule visiteur inconnu : " + unMatricule);
			}
			lesStocks = StockerDao.retournerCollectionDesStocksDUnVisiteur(unMatricule.trim());
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return lesStocks;
	}

	/**
	 * Ajoute des échantillons d'un médicament au stock d'un visiteur.
	 *
	 * Contrôles : le visiteur existe, le médicament existe, la quantité est un entier strictement positif.
	 * @return le nouveau stock de ce médicament pour ce visiteur
	 * @throws Exception avec un message destiné à l'utilisateur si un contrôle échoue
	 */
	public static Stocker ajouterEchantillons(String unMatricule, String unDepotLegal, String uneQuantite) throws Exception {
		Visiteur leVisiteur = VisiteurService.rechercherVisiteur(unMatricule);
		if (leVisiteur == null) {
			throw new Exception("Le matricule visiteur « " + unMatricule + " » n'existe pas.");
		}
		Medicament leMedicament = MedicamentService.rechercherMedicament(unDepotLegal);
		if (leMedicament == null) {
			throw new Exception("Le médicament « " + unDepotLegal + " » n'existe pas.");
		}
		if (uneQuantite == null || !ValidationUtils.estUnEntier(uneQuantite.trim()) || Integer.parseInt(uneQuantite.trim()) <= 0) {
			throw new Exception("La quantité doit être un nombre entier supérieur à 0.");
		}
		int nbMaj = StockerDao.ajouter(leVisiteur.getMatricule(), leMedicament.getDepotLegal(), Integer.parseInt(uneQuantite.trim()));
		if (nbMaj == 0) {
			throw new Exception("L'enregistrement dans la base de données a échoué.");
		}
		return StockerDao.rechercher(leVisiteur.getMatricule(), leMedicament.getDepotLegal());
	}

}
