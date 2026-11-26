
package gsb.tests;

import gsb.modele.Medecin;
import gsb.modele.Offrir;
import gsb.modele.Visite;
import gsb.modele.dao.MedecinDao;
import gsb.modele.dao.MedicamentDao;
import gsb.modele.dao.VisiteDao;
import gsb.modele.dao.VisiteurDao;

/**
 * Test de la classe VisiteDao : lecture, puis création, modification et suppression
 * d'une visite de test (la base est remise dans son état initial à la fin).
 */
public class VisiteDaoTest {

	private static final String REF_TEST = "vtest";

	public static void executer() {
		Verif.titre("VisiteDao");
		VisiteDao.supprimer(REF_TEST);   // au cas où un test précédent aurait été interrompu

		Visite uneVisite = VisiteDao.rechercher("v0001");
		Verif.verifier("rechercher(v0001) renvoie la visite du 2002-01-20", uneVisite != null && "2002-01-20".equals(uneVisite.getDateVisite()));
		Verif.verifier("la visite v0001 est rattachée au visiteur b59 et au médecin m001", uneVisite != null
				&& "b59".equals(uneVisite.getLeVisiteur().getMatricule()) && "m001".equals(uneVisite.getLeMedecin().getCodeMed()));
		Verif.verifier("rechercher(v9999) renvoie null (référence inexistante)", VisiteDao.rechercher("v9999") == null);
		Verif.verifier("retournerCollectionDesVisites() renvoie les 23 visites", VisiteDao.retournerCollectionDesVisites().size() == 23);
		Verif.verifier("retournerCollectionDesVisitesDUnVisiteur(b59) ne contient que des visites de b59",
				VisiteDao.retournerCollectionDesVisitesDUnVisiteur("b59").stream().allMatch(v -> "b59".equals(v.getLeVisiteur().getMatricule())));

		// création d'une visite avec deux échantillons offerts
		Medecin unMedecin = MedecinDao.rechercher("m002");
		Visite nouvelleVisite = new Visite(REF_TEST, "2026-11-20", "Visite de test", VisiteurDao.rechercher("a131"), unMedecin);
		nouvelleVisite.ajouterOffre(new Offrir(MedicamentDao.rechercher("AMOX45"), 3));
		nouvelleVisite.ajouterOffre(new Offrir(MedicamentDao.rechercher("ADIMOL9"), 2));
		Verif.verifier("une visite n'accepte pas de troisième échantillon",
				!nouvelleVisite.ajouterOffre(new Offrir(MedicamentDao.rechercher("BITALV"), 1)));
		Verif.verifier("creer() insère la visite de test (1 ligne)", VisiteDao.creer(nouvelleVisite) == 1);

		Visite relue = VisiteDao.rechercher(REF_TEST);
		Verif.verifier("la visite créée est relue avec ses deux échantillons", relue != null && relue.getLesOffres().size() == 2);
		Verif.verifier("échantillon 1 relu : AMOX45 x 3", relue != null && relue.getOffre(0) != null
				&& "AMOX45".equals(relue.getOffre(0).getLeMedicament().getDepotLegal()) && relue.getOffre(0).getQuantite() == 3);

		// modification
		relue.setCommentaire("Commentaire modifié");
		relue.getLesOffres().remove(1);
		Verif.verifier("modifier() met à jour la visite (1 ligne)", VisiteDao.modifier(relue) == 1);
		Visite modifiee = VisiteDao.rechercher(REF_TEST);
		Verif.verifier("le commentaire modifié est bien enregistré", modifiee != null && "Commentaire modifié".equals(modifiee.getCommentaire()));
		Verif.verifier("l'échantillon retiré a bien disparu (1 seul restant)", modifiee != null && modifiee.getLesOffres().size() == 1);

		// suppression
		Verif.verifier("supprimer() retire la visite de test (1 ligne)", VisiteDao.supprimer(REF_TEST) == 1);
		Verif.verifier("la visite supprimée n'est plus trouvée", VisiteDao.rechercher(REF_TEST) == null);
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
