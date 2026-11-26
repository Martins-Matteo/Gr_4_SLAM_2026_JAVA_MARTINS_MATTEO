
package gsb.service;

import gsb.modele.Medecin;
import gsb.modele.Medicament;
import gsb.modele.Offrir;
import gsb.modele.Visite;
import gsb.modele.Visiteur;
import gsb.modele.dao.VisiteDao;
import gsb.utils.DateUtils;
import gsb.utils.ValidationUtils;

import java.util.ArrayList;

/**
 * Règles de gestion des visites.
 *
 * Les méthodes de création et de modification reçoivent les valeurs telles qu'elles ont été
 * saisies à l'écran : tous les contrôles de saisie sont faits ici, ce qui permet de les tester
 * sans passer par l'interface graphique (voir gsb.tests.VisiteServiceTest).
 */
public class VisiteService {

	public static Visite rechercherVisite(String uneReference){
		Visite uneVisite = null;
		try{
			if (uneReference==null || uneReference.trim().isEmpty()) {
				throw new Exception("Donnee obligatoire : reference");
			}
			uneVisite = VisiteDao.rechercher(uneReference.trim());
		}
		catch(Exception e){
			System.out.println( e.getMessage());
		}
		return uneVisite;
	}

	public static ArrayList<Visite> retournerCollectionDesVisites(){
		return VisiteDao.retournerCollectionDesVisites();
	}

	public static ArrayList<Visite> retournerCollectionDesVisitesDUnVisiteur(String unMatricule){
		return VisiteDao.retournerCollectionDesVisitesDUnVisiteur(unMatricule);
	}

	/**
	 * Enregistre une nouvelle visite après contrôle des saisies.
	 * Contrôles de l'annexe : la référence n'existe pas déjà, le matricule visiteur existe, le médecin existe.
	 * @return la visite enregistrée
	 * @throws Exception avec un message destiné à l'utilisateur si un contrôle échoue
	 */
	public static Visite creerVisite(String reference, String dateSaisie, String commentaire,
			String matricule, String codeMedecin,
			String medicament1, String quantite1, String medicament2, String quantite2) throws Exception {
		controlerReference(reference);
		if (VisiteDao.rechercher(reference.trim()) != null) {
			throw new Exception("La référence « " + reference.trim() + " » existe déjà.");
		}
		Visite uneVisite = construireVisite(reference, dateSaisie, commentaire, matricule, codeMedecin,
				medicament1, quantite1, medicament2, quantite2);
		if (VisiteDao.creer(uneVisite) == 0) {
			throw new Exception("L'enregistrement dans la base de données a échoué.");
		}
		return uneVisite;
	}

	/**
	 * Met à jour une visite existante après contrôle des saisies (la référence ne change pas).
	 * @return la visite modifiée
	 * @throws Exception avec un message destiné à l'utilisateur si un contrôle échoue
	 */
	public static Visite modifierVisite(String reference, String dateSaisie, String commentaire,
			String matricule, String codeMedecin,
			String medicament1, String quantite1, String medicament2, String quantite2) throws Exception {
		controlerReference(reference);
		if (VisiteDao.rechercher(reference.trim()) == null) {
			throw new Exception("La visite « " + reference.trim() + " » n'existe pas.");
		}
		Visite uneVisite = construireVisite(reference, dateSaisie, commentaire, matricule, codeMedecin,
				medicament1, quantite1, medicament2, quantite2);
		if (VisiteDao.modifier(uneVisite) == 0) {
			throw new Exception("La mise à jour dans la base de données a échoué.");
		}
		return uneVisite;
	}

	// ------------------------------------------------------------------
	// contrôles communs à la création et à la modification
	// ------------------------------------------------------------------

	private static void controlerReference(String reference) throws Exception {
		if (reference == null || reference.trim().isEmpty()) {
			throw new Exception("La référence de la visite est obligatoire.");
		}
		if (reference.trim().length() > 5) {
			throw new Exception("La référence ne peut pas dépasser 5 caractères.");
		}
	}

	private static Visite construireVisite(String reference, String dateSaisie, String commentaire,
			String matricule, String codeMedecin,
			String medicament1, String quantite1, String medicament2, String quantite2) throws Exception {

		// date : saisie au format JJ/MM/AAAA, enregistrée au format AAAA-MM-JJ
		String dateBase = (dateSaisie == null) ? null : DateUtils.versFormatBase(dateSaisie);
		if (dateBase == null) {
			throw new Exception("La date doit être une date valide au format JJ/MM/AAAA.");
		}
		if (DateUtils.estDansLeFutur(dateBase)) {
			throw new Exception("La date de visite ne peut pas être dans le futur.");
		}

		String leCommentaire = (commentaire == null) ? "" : commentaire.trim();
		if (leCommentaire.length() > 100) {
			throw new Exception("Le commentaire ne peut pas dépasser 100 caractères.");
		}

		Visiteur leVisiteur = VisiteurService.rechercherVisiteur(matricule);
		if (leVisiteur == null) {
			throw new Exception("Le matricule visiteur « " + matricule + " » n'existe pas.");
		}

		Medecin leMedecin = MedecinService.rechercherMedecin(codeMedecin == null ? null : codeMedecin.trim());
		if (leMedecin == null) {
			throw new Exception("Le médecin « " + codeMedecin + " » n'existe pas.");
		}

		Visite uneVisite = new Visite(reference.trim(), dateBase, leCommentaire, leVisiteur, leMedecin);

		Offrir offre1 = construireOffre(medicament1, quantite1, 1);
		Offrir offre2 = construireOffre(medicament2, quantite2, 2);
		if (offre1 != null && offre2 != null
				&& offre1.getLeMedicament().getDepotLegal().equals(offre2.getLeMedicament().getDepotLegal())) {
			throw new Exception("Le même médicament ne peut pas être offert deux fois dans une visite.");
		}
		if (offre1 != null) uneVisite.ajouterOffre(offre1);
		if (offre2 != null) uneVisite.ajouterOffre(offre2);

		return uneVisite;
	}

	/**
	 * @return l'échantillon offert, ou null si ni médicament ni quantité n'ont été saisis
	 */
	private static Offrir construireOffre(String depotLegal, String quantite, int numero) throws Exception {
		boolean medicamentSaisi = depotLegal != null && !depotLegal.trim().isEmpty();
		boolean quantiteSaisie = quantite != null && !quantite.trim().isEmpty();
		if (!medicamentSaisi && !quantiteSaisie) {
			return null;
		}
		if (!medicamentSaisi) {
			throw new Exception("Échantillon " + numero + " : choisissez le médicament offert.");
		}
		Medicament leMedicament = MedicamentService.rechercherMedicament(depotLegal);
		if (leMedicament == null) {
			throw new Exception("Échantillon " + numero + " : le médicament « " + depotLegal + " » n'existe pas.");
		}
		if (!quantiteSaisie || !ValidationUtils.estUnEntier(quantite.trim()) || Integer.parseInt(quantite.trim()) <= 0) {
			throw new Exception("Échantillon " + numero + " : la quantité doit être un nombre entier supérieur à 0.");
		}
		return new Offrir(leMedicament, Integer.parseInt(quantite.trim()));
	}

}
