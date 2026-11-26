
package gsb.tests;

import gsb.modele.Medicament;
import gsb.modele.dao.MedicamentDao;

/**
 * Test de la classe MedicamentDao.
 */
public class MedicamentDaoTest {

	public static void executer() {
		Verif.titre("MedicamentDao");
		Medicament unMedicament = MedicamentDao.rechercher("AMOX45");
		Verif.verifier("rechercher(AMOX45) renvoie AMOXAR", unMedicament != null && "AMOXAR".equals(unMedicament.getNomCommercial()));
		Verif.verifier("la famille du médicament est lue (ABP)", unMedicament != null && "ABP".equals(unMedicament.getCodeFamille()));
		Verif.verifier("rechercher(XXX) renvoie null (dépôt légal inexistant)", MedicamentDao.rechercher("XXX") == null);
		Verif.verifier("retournerCollectionDesMedicaments() renvoie les 28 médicaments", MedicamentDao.retournerCollectionDesMedicaments().size() == 28);
		Verif.verifier("retournerDictionnaireDesMedicaments() contient la clé ADIMOL9", MedicamentDao.retournerDictionnaireDesMedicaments().containsKey("ADIMOL9"));
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
