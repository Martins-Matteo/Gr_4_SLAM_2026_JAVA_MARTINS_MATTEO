
package gsb.tests;

import gsb.modele.Medecin;
import gsb.modele.dao.MedecinDao;

/**
 * Test de la classe MedecinDao.
 */
public class MedecinDaoTest {

	public static void executer() {
		Verif.titre("MedecinDao");
		Medecin unMedecin = MedecinDao.rechercher("m001");
		Verif.verifier("rechercher(m001) renvoie SMITH", unMedecin != null && "SMITH".equals(unMedecin.getNom()));
		Verif.verifier("le médecin m001 est rattaché à sa localité (Guéret)", unMedecin != null && unMedecin.getLaLocalite() != null
				&& "Guéret".equals(unMedecin.getLaLocalite().getVille()));
		Verif.verifier("rechercher(zzzz) renvoie null (code inexistant)", MedecinDao.rechercher("zzzz") == null);
		Verif.verifier("retournerCollectionDesMedecins() renvoie les 20 médecins", MedecinDao.retournerCollectionDesMedecins().size() == 20);
		Verif.verifier("retournerDictionnaireDesMedecins() contient la clé m002", MedecinDao.retournerDictionnaireDesMedecins().containsKey("m002"));
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
