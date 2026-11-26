package gsb.modele;

/**
 * Visiteur médical du laboratoire GSB (table VISITEUR).
 * Comme pour Medecin, le code postal est remplacé par l'objet Localite correspondant.
 */
public class Visiteur {
	protected String matricule;
	protected String nom;
	protected String prenom;
	protected String login;
	protected String mdp;
	protected String adresse;
	protected Localite laLocalite;
	protected String telephone;
	protected String dateEntree;
	protected int prime;
	protected String codeUnite;
	protected String nomUnite;
	/**
	 * @param matricule
	 * @param nom
	 * @param prenom
	 * @param login
	 * @param mdp
	 * @param adresse
	 * @param laLocalite
	 * @param telephone
	 * @param dateEntree
	 * @param prime
	 * @param codeUnite
	 * @param nomUnite
	 */
	public Visiteur(String matricule, String nom, String prenom, String login, String mdp, String adresse, Localite laLocalite, String telephone, String dateEntree, int prime, String codeUnite, String nomUnite) {
		this.matricule = matricule;
		this.nom = nom;
		this.prenom = prenom;
		this.login = login;
		this.mdp = mdp;
		this.adresse = adresse;
		this.laLocalite = laLocalite;
		this.telephone = telephone;
		this.dateEntree = dateEntree;
		this.prime = prime;
		this.codeUnite = codeUnite;
		this.nomUnite = nomUnite;
	}
	/**
	 * @return Renvoie matricule.
	 */
	public String getMatricule() {
		return matricule;
	}
	/**
	 * @param matricule matricule à définir.
	 */
	public void setMatricule(String matricule) {
		this.matricule = matricule;
	}
	/**
	 * @return Renvoie nom.
	 */
	public String getNom() {
		return nom;
	}
	/**
	 * @param nom nom à définir.
	 */
	public void setNom(String nom) {
		this.nom = nom;
	}
	/**
	 * @return Renvoie prenom.
	 */
	public String getPrenom() {
		return prenom;
	}
	/**
	 * @param prenom prenom à définir.
	 */
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	/**
	 * @return Renvoie login.
	 */
	public String getLogin() {
		return login;
	}
	/**
	 * @param login login à définir.
	 */
	public void setLogin(String login) {
		this.login = login;
	}
	/**
	 * @return Renvoie mdp.
	 */
	public String getMdp() {
		return mdp;
	}
	/**
	 * @param mdp mdp à définir.
	 */
	public void setMdp(String mdp) {
		this.mdp = mdp;
	}
	/**
	 * @return Renvoie adresse.
	 */
	public String getAdresse() {
		return adresse;
	}
	/**
	 * @param adresse adresse à définir.
	 */
	public void setAdresse(String adresse) {
		this.adresse = adresse;
	}
	/**
	 * @return Renvoie laLocalite.
	 */
	public Localite getLaLocalite() {
		return laLocalite;
	}
	/**
	 * @param laLocalite laLocalite à définir.
	 */
	public void setLaLocalite(Localite laLocalite) {
		this.laLocalite = laLocalite;
	}
	/**
	 * @return Renvoie telephone.
	 */
	public String getTelephone() {
		return telephone;
	}
	/**
	 * @param telephone telephone à définir.
	 */
	public void setTelephone(String telephone) {
		this.telephone = telephone;
	}
	/**
	 * @return Renvoie dateEntree.
	 */
	public String getDateEntree() {
		return dateEntree;
	}
	/**
	 * @param dateEntree dateEntree à définir.
	 */
	public void setDateEntree(String dateEntree) {
		this.dateEntree = dateEntree;
	}
	/**
	 * @return Renvoie prime.
	 */
	public int getPrime() {
		return prime;
	}
	/**
	 * @param prime prime à définir.
	 */
	public void setPrime(int prime) {
		this.prime = prime;
	}
	/**
	 * @return Renvoie codeUnite.
	 */
	public String getCodeUnite() {
		return codeUnite;
	}
	/**
	 * @param codeUnite codeUnite à définir.
	 */
	public void setCodeUnite(String codeUnite) {
		this.codeUnite = codeUnite;
	}
	/**
	 * @return Renvoie nomUnite.
	 */
	public String getNomUnite() {
		return nomUnite;
	}
	/**
	 * @param nomUnite nomUnite à définir.
	 */
	public void setNomUnite(String nomUnite) {
		this.nomUnite = nomUnite;
	}
}
