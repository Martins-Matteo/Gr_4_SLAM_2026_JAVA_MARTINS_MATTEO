
package gsb.tests;

import gsb.modele.Stocker;
import gsb.modele.dao.StockerDao;
import gsb.service.StockerService;

/**
 * Test des contrôles de saisie de StockerService (ajout d'échantillons à un visiteur).
 * Le test travaille sur le couple visiteur a55 / médicament URIEG6, absent du jeu d'essai,
 * pour ne pas modifier les données de démonstration. La base est remise dans son état initial à la fin.
 */
public class StockerServiceTest {

	public static void executer() {
		Verif.titre("StockerService - contrôles de saisie");
		Stocker existant = StockerDao.rechercher("a55", "URIEG6");
		if (existant != null) StockerDao.supprimer(existant.getId());

		Verif.verifierRefus("matricule visiteur inexistant", "matricule",
				() -> StockerService.ajouterEchantillons("zz99", "URIEG6", "5"));
		Verif.verifierRefus("médicament inexistant", "médicament",
				() -> StockerService.ajouterEchantillons("a55", "XXX", "5"));
		Verif.verifierRefus("quantité nulle", "quantité",
				() -> StockerService.ajouterEchantillons("a55", "URIEG6", "0"));
		Verif.verifierRefus("quantité négative", "quantité",
				() -> StockerService.ajouterEchantillons("a55", "URIEG6", "-4"));
		Verif.verifierRefus("quantité non numérique", "quantité",
				() -> StockerService.ajouterEchantillons("a55", "URIEG6", "abc"));
		Verif.verifier("aucun stock n'a été créé après ces refus", StockerDao.rechercher("a55", "URIEG6") == null);

		Verif.titre("StockerService - ajouts valides");
		try {
			Stocker apres1 = StockerService.ajouterEchantillons("a55", "URIEG6", "5");
			Verif.verifier("ajout de 5 échantillons : stock = 5", apres1 != null && apres1.getQuantite() == 5);
			Stocker apres2 = StockerService.ajouterEchantillons("a55", "URIEG6", "2");
			Verif.verifier("nouvel ajout de 2 : stock cumulé = 7", apres2 != null && apres2.getQuantite() == 7);
			Verif.verifier("retournerStocksDUnVisiteur(a55) contient le médicament",
					StockerService.retournerStocksDUnVisiteur("a55").stream().anyMatch(s -> s.getQuantite() == 7));
			StockerDao.supprimer(apres2.getId());
		} catch (Exception e) {
			Verif.verifier("ajouts valides : erreur inattendue « " + e.getMessage() + " »", false);
		}
		Verif.verifier("retournerStocksDUnVisiteur(zz99) renvoie une liste vide", StockerService.retournerStocksDUnVisiteur("zz99").isEmpty());
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
