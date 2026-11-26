
package gsb.tests;

import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteurDao;

/**
 * Test de la classe VisiteurDao.
 */
public class VisiteurDaoTest {

	public static void executer() {
		Verif.titre("VisiteurDao");
		Visiteur unVisiteur = VisiteurDao.rechercher("a131");
		Verif.verifier("rechercher(a131) renvoie Villechalane", unVisiteur != null && "Villechalane".equals(unVisiteur.getNom()));
		Verif.verifier("le visiteur a131 est rattaché à sa localité (Cahors)", unVisiteur != null && unVisiteur.getLaLocalite() != null
				&& "Cahors".equals(unVisiteur.getLaLocalite().getVille()));
		Verif.verifier("la date d'entrée est ramenée au format AAAA-MM-JJ (2005-12-21)", unVisiteur != null && "2005-12-21".equals(unVisiteur.getDateEntree()));
		Verif.verifier("rechercher(zz99) renvoie null (matricule inexistant)", VisiteurDao.rechercher("zz99") == null);
		Verif.verifier("retournerCollectionDesVisiteurs() renvoie les 27 visiteurs", VisiteurDao.retournerCollectionDesVisiteurs().size() == 27);
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
