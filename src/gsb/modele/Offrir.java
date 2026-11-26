package gsb.modele;

/**
 * Échantillon offert au médecin pendant une visite : un médicament et une quantité.
 * 
 * La base fournie n'a pas de table OFFRIR : les offres sont enregistrées dans la table
 * VISITE (colonnes MED_OFFERT_1 / QUANTITE_MED_1 et MED_OFFERT_2 / QUANTITE_MED_2).
 * Cette classe n'a donc pas de DAO propre : c'est VisiteDao qui lit et écrit les offres.
 */
public class Offrir {
	protected Medicament leMedicament;
	protected int quantite;
	/**
	 * @param leMedicament
	 * @param quantite
	 */
	public Offrir(Medicament leMedicament, int quantite) {
		this.leMedicament = leMedicament;
		this.quantite = quantite;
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
