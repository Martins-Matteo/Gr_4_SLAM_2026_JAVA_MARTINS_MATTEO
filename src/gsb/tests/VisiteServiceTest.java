
package gsb.tests;

import gsb.modele.Visite;
import gsb.modele.dao.VisiteDao;
import gsb.service.VisiteService;

/**
 * Test des contrôles de saisie de VisiteService (création et modification d'une visite).
 * Chaque saisie incorrecte doit être refusée avec un message explicite.
 * La base est remise dans son état initial à la fin.
 */
public class VisiteServiceTest {

	private static final String REF_TEST = "vtest";

	public static void executer() {
		Verif.titre("VisiteService - recherche");
		Verif.verifier("rechercherVisite(v0001) renvoie la visite", VisiteService.rechercherVisite("v0001") != null);
		Verif.verifier("rechercherVisite(\"\") renvoie null (donnée obligatoire)", VisiteService.rechercherVisite("") == null);

		Verif.titre("VisiteService - contrôles de saisie à la création");
		VisiteDao.supprimer(REF_TEST);

		Verif.verifierRefus("référence vide", "obligatoire",
				() -> VisiteService.creerVisite("", "20/11/2026", "", "a131", "m001", "", "", "", ""));
		Verif.verifierRefus("référence de plus de 5 caractères", "5 caractères",
				() -> VisiteService.creerVisite("v12345", "20/11/2026", "", "a131", "m001", "", "", "", ""));
		Verif.verifierRefus("référence déjà existante (v0001)", "existe déjà",
				() -> VisiteService.creerVisite("v0001", "20/11/2026", "", "a131", "m001", "", "", "", ""));
		Verif.verifierRefus("date invalide (31/02/2026)", "JJ/MM/AAAA",
				() -> VisiteService.creerVisite(REF_TEST, "31/02/2026", "", "a131", "m001", "", "", "", ""));
		Verif.verifierRefus("date au mauvais format (2026-11-20)", "JJ/MM/AAAA",
				() -> VisiteService.creerVisite(REF_TEST, "2026-11-20", "", "a131", "m001", "", "", "", ""));
		Verif.verifierRefus("date dans le futur (01/01/2099)", "futur",
				() -> VisiteService.creerVisite(REF_TEST, "01/01/2099", "", "a131", "m001", "", "", "", ""));
		Verif.verifierRefus("commentaire de plus de 100 caractères", "100 caractères",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "x".repeat(101), "a131", "m001", "", "", "", ""));
		Verif.verifierRefus("matricule visiteur inexistant (zz99)", "matricule",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "", "zz99", "m001", "", "", "", ""));
		Verif.verifierRefus("médecin inexistant (zzzz)", "médecin",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "", "a131", "zzzz", "", "", "", ""));
		Verif.verifierRefus("médicament offert inexistant", "n'existe pas",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "", "a131", "m001", "XXX", "2", "", ""));
		Verif.verifierRefus("quantité offerte nulle", "quantité",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "", "a131", "m001", "AMOX45", "0", "", ""));
		Verif.verifierRefus("quantité offerte non numérique", "quantité",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "", "a131", "m001", "AMOX45", "abc", "", ""));
		Verif.verifierRefus("quantité saisie sans médicament", "choisissez le médicament",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "", "a131", "m001", "", "3", "", ""));
		Verif.verifierRefus("même médicament offert deux fois", "deux fois",
				() -> VisiteService.creerVisite(REF_TEST, "20/11/2026", "", "a131", "m001", "AMOX45", "2", "AMOX45", "1"));
		Verif.verifier("aucune visite de test n'a été enregistrée après ces refus", VisiteDao.rechercher(REF_TEST) == null);

		Verif.titre("VisiteService - création et modification valides");
		try {
			Visite creee = VisiteService.creerVisite(REF_TEST, "20/11/2026", "Présentation AMOXAR", "a131", "m002", "AMOX45", "3", "", "");
			Verif.verifier("création valide acceptée", creee != null);
			Visite relue = VisiteDao.rechercher(REF_TEST);
			Verif.verifier("la visite est enregistrée avec la date convertie (2026-11-20)", relue != null && "2026-11-20".equals(relue.getDateVisite()));
			Verif.verifier("l'échantillon offert est enregistré (AMOX45 x 3)", relue != null && relue.getLesOffres().size() == 1
					&& relue.getOffre(0).getQuantite() == 3);

			VisiteService.modifierVisite(REF_TEST, "19/11/2026", "Visite décalée", "a131", "m002", "AMOX45", "3", "ADIMOL9", "1");
			Visite modifiee = VisiteDao.rechercher(REF_TEST);
			Verif.verifier("modification valide enregistrée (date, commentaire, 2e échantillon)", modifiee != null
					&& "2026-11-19".equals(modifiee.getDateVisite()) && "Visite décalée".equals(modifiee.getCommentaire())
					&& modifiee.getLesOffres().size() == 2);
		} catch (Exception e) {
			Verif.verifier("création / modification valides : erreur inattendue « " + e.getMessage() + " »", false);
		}
		Verif.verifierRefus("modification d'une visite inexistante (v9999)", "n'existe pas",
				() -> VisiteService.modifierVisite("v9999", "20/11/2026", "", "a131", "m001", "", "", "", ""));

		VisiteDao.supprimer(REF_TEST);
		Verif.verifier("nettoyage : la visite de test est supprimée", VisiteDao.rechercher(REF_TEST) == null);
	}

	public static void main(String[] args) {
		executer();
		Verif.bilan();
	}

}
