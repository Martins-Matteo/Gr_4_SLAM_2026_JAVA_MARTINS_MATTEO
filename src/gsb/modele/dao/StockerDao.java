
package gsb.modele.dao;

import gsb.modele.Medicament;
import gsb.modele.Stocker;
import gsb.modele.Visiteur;

import java.sql.ResultSet;
import java.util.ArrayList;

/**
 * Accès aux données de la table STOCK : échantillons de médicaments détenus par les visiteurs.
 */
public class StockerDao {

	/**
	 * @return le stock d'un médicament pour un visiteur, ou null si le visiteur n'en a pas
	 */
	public static Stocker rechercher(String matricule, String depotLegal){
		Stocker unStock = null;
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				"select STOCK_ID, STOCK from STOCK where MATRICULE = ? and MED_DEPOTLEGAL = ?", matricule, depotLegal);
		try {
			if (reqSelection.next()) {
				int id = reqSelection.getInt("STOCK_ID");
				int quantite = reqSelection.getInt("STOCK");
				ConnexionMySql.fermerConnexionBd();
				unStock = new Stocker(id, VisiteurDao.rechercher(matricule), MedicamentDao.rechercher(depotLegal), quantite);
			}
		}
		catch(Exception e) {
			System.out.println("erreur StockerDao.rechercher : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		return unStock;
	}

	/**
	 * @return tous les stocks d'échantillons d'un visiteur, triés par nom de médicament
	 */
	public static ArrayList<Stocker> retournerCollectionDesStocksDUnVisiteur(String matricule){
		ArrayList<Stocker> lesStocks = new ArrayList<Stocker>();
		ArrayList<Integer> lesId = new ArrayList<Integer>();
		ArrayList<String> lesDepots = new ArrayList<String>();
		ArrayList<Integer> lesQuantites = new ArrayList<Integer>();
		ResultSet reqSelection = ConnexionMySql.execReqSelection(
				"select S.STOCK_ID, S.MED_DEPOTLEGAL, S.STOCK from STOCK S"
				+ " join MEDICAMENT M on M.MED_DEPOTLEGAL = S.MED_DEPOTLEGAL"
				+ " where S.MATRICULE = ? order by M.MED_NOMCOMMERCIAL", matricule);
		try {
			while (reqSelection.next()) {
				lesId.add(reqSelection.getInt(1));
				lesDepots.add(reqSelection.getString(2));
				lesQuantites.add(reqSelection.getInt(3));
			}
		}
		catch(Exception e) {
			System.out.println("erreur retournerCollectionDesStocksDUnVisiteur : " + e.getMessage());
		}
		ConnexionMySql.fermerConnexionBd();
		if (!lesId.isEmpty()) {
			Visiteur leVisiteur = VisiteurDao.rechercher(matricule);
			for (int i = 0; i < lesId.size(); i++) {
				Medicament leMedicament = MedicamentDao.rechercher(lesDepots.get(i));
				lesStocks.add(new Stocker(lesId.get(i), leVisiteur, leMedicament, lesQuantites.get(i)));
			}
		}
		return lesStocks;
	}

	/**
	 * Ajoute des échantillons au stock d'un visiteur : la quantité s'ajoute au stock
	 * existant, ou une nouvelle ligne est créée si le visiteur n'avait pas ce médicament.
	 * @return le nombre de lignes mises à jour (1 si l'ajout a réussi, 0 sinon)
	 */
	public static int ajouter(String matricule, String depotLegal, int quantite){
		Stocker stockExistant = rechercher(matricule, depotLegal);
		if (stockExistant != null) {
			return ConnexionMySql.execReqMaj("update STOCK set STOCK = STOCK + ? where STOCK_ID = ?",
					quantite, stockExistant.getId());
		}
		return ConnexionMySql.execReqMaj("insert into STOCK (MED_DEPOTLEGAL, MATRICULE, STOCK) values (?, ?, ?)",
				depotLegal, matricule, quantite);
	}

	public static int supprimer(int id){
		return ConnexionMySql.execReqMaj("delete from STOCK where STOCK_ID = ?", id);
	}

}
