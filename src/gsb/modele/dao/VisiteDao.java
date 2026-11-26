
package gsb.modele.dao;

import gsb.modele.Offrir;
import gsb.modele.Visite;

import java.sql.ResultSet;
import java.util.ArrayList;

/**
 * Accès aux données de la table VISITE.
 *
 * Les échantillons offerts sont stockés dans la table VISITE elle-même
 * (MED_OFFERT_1 / QUANTITE_MED_1 et MED_OFFERT_2 / QUANTITE_MED_2) :
 * c'est donc cette classe qui les lit et les écrit.
 */
public class VisiteDao {

	public static Visite rechercher(String reference){
		Visite uneVisite = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection("select * from VISITE where REFERENCE = ?", reference);
		try {
			if (reqSelection.next()) {
				String ref = reqSelection.getString("REFERENCE");
				String dateVisite = reqSelection.getString("DATEVISITE");
				String commentaire = reqSelection.getString("COMMENTAIRE");
				String matricule = reqSelection.getString("MATRICULE");
				String codeMed = reqSelection.getString("CODEMED");
				String medOffert1 = reqSelection.getString("MED_OFFERT_1");
				int quantite1 = reqSelection.getInt("QUANTITE_MED_1");
				String medOffert2 = reqSelection.getString("MED_OFFERT_2");
				int quantite2 = reqSelection.getInt("QUANTITE_MED_2");
				ConnexionMySql.fermerConnexionBd();

				uneVisite = new Visite(ref, dateVisite, commentaire,
						VisiteurDao.rechercher(matricule), MedecinDao.rechercher(codeMed));
				if (medOffert1 != null) {
					uneVisite.ajouterOffre(new Offrir(MedicamentDao.rechercher(medOffert1), quantite1));
				}
				if (medOffert2 != null) {
					uneVisite.ajouterOffre(new Offrir(MedicamentDao.rechercher(medOffert2), quantite2));
				}
			}
		}
		catch(Exception e) {
			System.out.println("erreur VisiteDao.rechercher(" + reference + ") : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return uneVisite;
	}

	/**
	 * Lit les références renvoyées par une requête, puis referme la connexion.
	 */
	private static ArrayList<String> retournerLesReferences(String laRequete, Object... lesParametres){
		ArrayList<String> lesReferences = new ArrayList<String>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(laRequete, lesParametres);
		try {
			while (reqSelection.next()) {
				lesReferences.add(reqSelection.getString(1));
			}
		}
		catch (Exception e) {
			System.out.println("erreur lecture des references de visite : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return lesReferences;
	}

	/**
	 * @return toutes les visites, de la plus récente à la plus ancienne
	 */
	public static ArrayList<Visite> retournerCollectionDesVisites(){
		ArrayList<Visite> collectionDesVisites = new ArrayList<Visite>();
		for (String reference : retournerLesReferences("select REFERENCE from VISITE order by DATEVISITE desc")) {
			collectionDesVisites.add(VisiteDao.rechercher(reference));
		}
		return collectionDesVisites;
	}

	/**
	 * @return les visites d'un visiteur, de la plus récente à la plus ancienne
	 */
	public static ArrayList<Visite> retournerCollectionDesVisitesDUnVisiteur(String matricule){
		ArrayList<Visite> collectionDesVisites = new ArrayList<Visite>();
		for (String reference : retournerLesReferences(
				"select REFERENCE from VISITE where MATRICULE = ? order by DATEVISITE desc", matricule)) {
			collectionDesVisites.add(VisiteDao.rechercher(reference));
		}
		return collectionDesVisites;
	}

	/**
	 * @return le code du médicament et la quantité de l'offre numéro i, ou null s'il n'y en a pas
	 */
	private static Object[] valeursOffre(Visite uneVisite, int i){
		Offrir uneOffre = uneVisite.getOffre(i);
		if (uneOffre == null) {
			return new Object[] { null, null };
		}
		return new Object[] { uneOffre.getLeMedicament().getDepotLegal(), uneOffre.getQuantite() };
	}

	/**
	 * Enregistre une nouvelle visite et ses échantillons offerts.
	 * @return 1 si l'enregistrement a réussi, 0 sinon
	 */
	public static int creer(Visite uneVisite){
		Object[] offre1 = valeursOffre(uneVisite, 0);
		Object[] offre2 = valeursOffre(uneVisite, 1);
		return ConnexionMySql.execReqMaj(
				"insert into VISITE (REFERENCE, DATEVISITE, COMMENTAIRE, MATRICULE, CODEMED,"
				+ " MED_OFFERT_1, QUANTITE_MED_1, MED_OFFERT_2, QUANTITE_MED_2)"
				+ " values (?, ?, ?, ?, ?, ?, ?, ?, ?)",
				uneVisite.getReference(), uneVisite.getDateVisite(), uneVisite.getCommentaire(),
				uneVisite.getLeVisiteur().getMatricule(), uneVisite.getLeMedecin().getCodeMed(),
				offre1[0], offre1[1], offre2[0], offre2[1]);
	}

	/**
	 * Met à jour une visite existante (la référence ne change pas).
	 * @return 1 si la mise à jour a réussi, 0 sinon
	 */
	public static int modifier(Visite uneVisite){
		Object[] offre1 = valeursOffre(uneVisite, 0);
		Object[] offre2 = valeursOffre(uneVisite, 1);
		return ConnexionMySql.execReqMaj(
				"update VISITE set DATEVISITE = ?, COMMENTAIRE = ?, MATRICULE = ?, CODEMED = ?,"
				+ " MED_OFFERT_1 = ?, QUANTITE_MED_1 = ?, MED_OFFERT_2 = ?, QUANTITE_MED_2 = ?"
				+ " where REFERENCE = ?",
				uneVisite.getDateVisite(), uneVisite.getCommentaire(),
				uneVisite.getLeVisiteur().getMatricule(), uneVisite.getLeMedecin().getCodeMed(),
				offre1[0], offre1[1], offre2[0], offre2[1], uneVisite.getReference());
	}

	public static int supprimer(String reference){
		return ConnexionMySql.execReqMaj("delete from VISITE where REFERENCE = ?", reference);
	}

}
