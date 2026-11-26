
package gsb.tests;

import gsb.service.LocaliteService;
import gsb.service.MedicamentService;
import gsb.service.VisiteurService;

/**
 * Tests des services de consultation : localités, médicaments, visiteurs.
 */
public class AutresServicesTest {

	public static void executer() {
		Verif.titre("LocaliteService, MedicamentService, VisiteurService");
		Verif.verifier("rechercherLocalite(46000) renvoie Cahors", LocaliteService.rechercherLocalite("46000") != null);
		Verif.verifier("rechercherLocalite(ABC) renvoie null (code postal invalide)", LocaliteService.rechercherLocalite("ABC") == null);
		Verif.verifier("rechercherMedicament(AMOX45) renvoie AMOXAR", MedicamentService.rechercherMedicament("AMOX45") != null);
		Verif.verifier("rechercherMedicament(\"  \") renvoie null (donnée obligatoire)", MedicamentService.rechercherMedicament("  ") == null);
		Verif.verifier("retournerCollectionDesMedicaments() renvoie 28 médicaments", MedicamentService.retournerCollectionDesMedicaments().size() == 28);
		Verif.verifier("rechercherVisiteur(a131) renvoie Villechalane", VisiteurService.rechercherVisiteur("a131") != null);
		Verif.verifier("rechercherVisiteur(\"\") renvoie null (donnée obligatoire)", VisiteurService.rechercherVisiteur("") == null);
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
