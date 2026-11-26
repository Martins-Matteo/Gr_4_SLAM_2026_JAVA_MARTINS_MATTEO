package gsb.modele;

/**
 * Stock d'échantillons d'un médicament détenu par un visiteur (table STOCK).
 */
public class Stocker {
	protected int id;
	protected Visiteur leVisiteur;
	protected Medicament leMedicament;
	protected int quantite;
	/**
	 * @param id
	 * @param leVisiteur
	 * @param leMedicament
	 * @param quantite
	 */
	public Stocker(int id, Visiteur leVisiteur, Medicament leMedicament, int quantite) {
		this.id = id;
		this.leVisiteur = leVisiteur;
		this.leMedicament = leMedicament;
		this.quantite = quantite;
	}
	/**
	 * @return Renvoie id.
	 */
	public int getId() {
		return id;
	}
	/**
	 * @param id id à définir.
	 */
	public void setId(int id) {
		this.id = id;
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
	 * @return Renvoie leMedicament.
	 */
	public Medicament getLeMedicament() {
		return leMedicament;
	}
	/**
	 * @param leMedicament leMedicament à définir.
	 */
	public void setLeMedicament(Medicament leMedicament) {
		this.leMedicament = leMedicament;
	}
	/**
	 * @return Renvoie quantite.
	 */
	public int getQuantite() {
		return quantite;
	}
	/**
	 * @param quantite quantite à définir.
	 */
	public void setQuantite(int quantite) {
		this.quantite = quantite;
	}
}
