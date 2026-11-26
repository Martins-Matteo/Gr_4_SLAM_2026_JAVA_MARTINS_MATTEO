
package gsb.tests;

import gsb.modele.Medecin;
import gsb.service.MedecinService;

/**
 * Test de la classe MedecinService (même principe que la version fournie,
 * avec un affichage OK / KO).
 */
public class MedecinServiceTest {

	public static void executer() {
		Verif.titre("MedecinService");
		Medecin unMedecin = MedecinService.rechercherMedecin("m002");
		Verif.verifier("rechercherMedecin(m002) renvoie DURAND Paul", unMedecin != null
				&& "DURAND".equals(unMedecin.getNom()) && "PAUL".equals(unMedecin.getPrenom()));
		Verif.verifier("le médecin m002 est à Marseille (13015)", unMedecin != null
				&& "13015".equals(unMedecin.getLaLocalite().getCodePostal()) && "Marseille".equals(unMedecin.getLaLocalite().getVille()));
		Verif.verifier("rechercherMedecin(null) renvoie null (donnée obligatoire)", MedecinService.rechercherMedecin(null) == null);
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
