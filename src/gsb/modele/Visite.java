package gsb.modele;

import java.util.ArrayList;

/**
 * Visite d'un visiteur médical chez un médecin (table VISITE).
 * 
 * La date est conservée au format de la base (AAAA-MM-JJ).
 * Une visite peut donner lieu à l'offre d'au plus deux échantillons de médicaments,
 * car la table VISITE ne prévoit que deux emplacements (voir la classe Offrir).
 */
public class Visite {
	// nombre maximum d'échantillons offerts par visite (deux emplacements dans la table VISITE)
	public static final int NB_OFFRES_MAX = 2;

	protected String reference;
	protected String dateVisite;
	protected String commentaire;
	protected Visiteur leVisiteur;
	protected Medecin leMedecin;
	protected ArrayList<Offrir> lesOffres;
	/**
	 * @param reference
	 * @param dateVisite
	 * @param commentaire
	 * @param leVisiteur
	 * @param leMedecin
	 */
	public Visite(String reference, String dateVisite, String commentaire, Visiteur leVisiteur, Medecin leMedecin) {
		this.reference = reference;
		this.dateVisite = dateVisite;
		this.commentaire = commentaire;
		this.leVisiteur = leVisiteur;
		this.leMedecin = leMedecin;
		this.lesOffres = new ArrayList<Offrir>();
	}
	/**
	 * @return Renvoie reference.
	 */
	public String getReference() {
		return reference;
	}
	/**
	 * @param reference reference à définir.
	 */
	public void setReference(String reference) {
		this.reference = reference;
	}
	/**
	 * @return Renvoie dateVisite.
	 */
	public String getDateVisite() {
		return dateVisite;
	}
	/**
	 * @param dateVisite dateVisite à définir.
	 */
	public void setDateVisite(String dateVisite) {
		this.dateVisite = dateVisite;
	}
	/**
	 * @return Renvoie commentaire.
	 */
	public String getCommentaire() {
		return commentaire;
	}
	/**
	 * @param commentaire commentaire à définir.
	 */
	public void setCommentaire(String commentaire) {
		this.commentaire = commentaire;
	}
	/**
	 * @return Renvoie leVisiteur.
	 */
	public Visiteur getLeVisiteur() {
		return leVisiteur;
	}
	/**
	 * @param leVisiteur leVisiteur à définir.
	 */
	public void setLeVisiteur(Visiteur leVisiteur) {
		this.leVisiteur = leVisiteur;
	}
	/**
	 * @return Renvoie leMedecin.
	 */
	public Medecin getLeMedecin() {
		return leMedecin;
	}
	/**
	 * @param leMedecin leMedecin à définir.
	 */
	public void setLeMedecin(Medecin leMedecin) {
		this.leMedecin = leMedecin;
	}
	/**
	 * @return Renvoie la liste des échantillons offerts (0, 1 ou 2).
	 */
	public ArrayList<Offrir> getLesOffres() {
		return lesOffres;
	}
	/**
	 * Ajoute un échantillon offert à la visite.
	 * @return false si la visite contient déjà le nombre maximum d'offres
	 */
	public boolean ajouterOffre(Offrir uneOffre) {
		if (lesOffres.size() >= NB_OFFRES_MAX) {
			return false;
		}
		lesOffres.add(uneOffre);
		return true;
	}
	/**
	 * @return l'offre numéro i (0 ou 1), ou null si elle n'existe pas
	 */
	public Offrir getOffre(int i) {
		if (i < lesOffres.size()) {
			return lesOffres.get(i);
		}
		return null;
	}
}
