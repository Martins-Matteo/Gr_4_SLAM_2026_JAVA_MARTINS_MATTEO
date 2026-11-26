package gsb.modele;

/**
 * Médicament du catalogue GSB (table MEDICAMENT).
 * La famille du médicament est stockée directement dans la table (FAM_CODE, FAM_LIBELLE).
 */
public class Medicament {
	protected String depotLegal;
	protected String nomCommercial;
	protected String composition;
	protected String effets;
	protected String contreIndic;
	protected float prixEchantillon;
	protected String codeFamille;
	protected String libelleFamille;
	/**
	 * @param depotLegal
	 * @param nomCommercial
	 * @param composition
	 * @param effets
	 * @param contreIndic
	 * @param prixEchantillon
	 * @param codeFamille
	 * @param libelleFamille
	 */
	public Medicament(String depotLegal, String nomCommercial, String composition, String effets, String contreIndic, float prixEchantillon, String codeFamille, String libelleFamille) {
		this.depotLegal = depotLegal;
		this.nomCommercial = nomCommercial;
		this.composition = composition;
		this.effets = effets;
		this.contreIndic = contreIndic;
		this.prixEchantillon = prixEchantillon;
		this.codeFamille = codeFamille;
		this.libelleFamille = libelleFamille;
	}
	/**
	 * @return Renvoie depotLegal.
	 */
	public String getDepotLegal() {
		return depotLegal;
	}
	/**
	 * @param depotLegal depotLegal à définir.
	 */
	public void setDepotLegal(String depotLegal) {
		this.depotLegal = depotLegal;
	}
	/**
	 * @return Renvoie nomCommercial.
	 */
	public String getNomCommercial() {
		return nomCommercial;
	}
	/**
	 * @param nomCommercial nomCommercial à définir.
	 */
	public void setNomCommercial(String nomCommercial) {
		this.nomCommercial = nomCommercial;
	}
	/**
	 * @return Renvoie composition.
	 */
	public String getComposition() {
		return composition;
	}
	/**
	 * @param composition composition à définir.
	 */
	public void setComposition(String composition) {
		this.composition = composition;
	}
	/**
	 * @return Renvoie effets.
	 */
	public String getEffets() {
		return effets;
	}
	/**
	 * @param effets effets à définir.
	 */
	public void setEffets(String effets) {
		this.effets = effets;
	}
	/**
	 * @return Renvoie contreIndic.
	 */
	public String getContreIndic() {
		return contreIndic;
	}
	/**
	 * @param contreIndic contreIndic à définir.
	 */
	public void setContreIndic(String contreIndic) {
		this.contreIndic = contreIndic;
	}
	/**
	 * @return Renvoie prixEchantillon.
	 */
	public float getPrixEchantillon() {
		return prixEchantillon;
	}
	/**
	 * @param prixEchantillon prixEchantillon à définir.
	 */
	public void setPrixEchantillon(float prixEchantillon) {
		this.prixEchantillon = prixEchantillon;
	}
	/**
	 * @return Renvoie codeFamille.
	 */
	public String getCodeFamille() {
		return codeFamille;
	}
	/**
	 * @param codeFamille codeFamille à définir.
	 */
	public void setCodeFamille(String codeFamille) {
		this.codeFamille = codeFamille;
	}
	/**
	 * @return Renvoie libelleFamille.
	 */
	public String getLibelleFamille() {
		return libelleFamille;
	}
	/**
	 * @param libelleFamille libelleFamille à définir.
	 */
	public void setLibelleFamille(String libelleFamille) {
		this.libelleFamille = libelleFamille;
	}
}
