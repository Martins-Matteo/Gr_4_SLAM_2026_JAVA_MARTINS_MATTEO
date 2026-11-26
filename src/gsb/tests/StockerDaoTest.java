
package gsb.tests;

import gsb.modele.Stocker;
import gsb.modele.dao.StockerDao;

/**
 * Test de la classe StockerDao.
 * Le test travaille sur le couple visiteur a55 / médicament URIEG6, absent du jeu d'essai,
 * pour ne pas modifier les données de démonstration. La base est remise dans son état initial à la fin.
 */
public class StockerDaoTest {

	public static void executer() {
		Verif.titre("StockerDao");
		// état initial propre pour le couple testé
		Stocker existant = StockerDao.rechercher("a55", "URIEG6");
		if (existant != null) StockerDao.supprimer(existant.getId());

		Verif.verifier("rechercher() renvoie null tant que le visiteur n'a pas ce médicament", StockerDao.rechercher("a55", "URIEG6") == null);
		Verif.verifier("ajouter(a55, URIEG6, 5) crée une ligne de stock", StockerDao.ajouter("a55", "URIEG6", 5) == 1);
		Stocker unStock = StockerDao.rechercher("a55", "URIEG6");
		Verif.verifier("le stock vaut 5", unStock != null && unStock.getQuantite() == 5);
		Verif.verifier("ajouter(a55, URIEG6, 3) met à jour la même ligne", StockerDao.ajouter("a55", "URIEG6", 3) == 1);
		Stocker cumul = StockerDao.rechercher("a55", "URIEG6");
		Verif.verifier("le stock est cumulé : 8, sur la même ligne", cumul != null && cumul.getQuantite() == 8 && cumul.getId() == unStock.getId());
		Verif.verifier("retournerCollectionDesStocksDUnVisiteur(a55) contient ce médicament",
				StockerDao.retournerCollectionDesStocksDUnVisiteur("a55").stream().anyMatch(s -> "URIEG6".equals(s.getLeMedicament().getDepotLegal())));
		Verif.verifier("supprimer() retire la ligne de test", StockerDao.supprimer(cumul.getId()) == 1);
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
