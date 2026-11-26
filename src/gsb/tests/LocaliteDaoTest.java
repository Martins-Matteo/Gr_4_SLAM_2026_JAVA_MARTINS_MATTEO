
package gsb.tests;

import gsb.modele.Localite;
import gsb.modele.dao.LocaliteDao;

/**
 * Test de la classe LocaliteDao.
 */
public class LocaliteDaoTest {

	public static void executer() {
		Verif.titre("LocaliteDao");
		Localite uneLocalite = LocaliteDao.rechercher("46000");
		Verif.verifier("rechercher(46000) renvoie Cahors", uneLocalite != null && "Cahors".equals(uneLocalite.getVille()));
		Verif.verifier("rechercher(99999) renvoie null (code inexistant)", LocaliteDao.rechercher("99999") == null);
		Verif.verifier("retournerCollectionDesLocalites() renvoie les 20 localités", LocaliteDao.retournerCollectionDesLocalites().size() == 20);
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
