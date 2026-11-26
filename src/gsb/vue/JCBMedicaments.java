
package gsb.vue;

import gsb.modele.Medicament;

import java.util.ArrayList;

import javax.swing.JComboBox;

/**
 * Liste déroulante des médicaments, réutilisée dans plusieurs fenêtres.
 * Chaque élément affiche « DEPOT - NOM COMMERCIAL » ; getCodeChoisi() renvoie le dépôt légal.
 */
public class JCBMedicaments extends JComboBox<String> {

	private static final long serialVersionUID = 1L;
	private static final String SEPARATEUR = " - ";

	/**
	 * @param lesMedicaments médicaments à proposer
	 * @param avecChoixVide true pour proposer en premier un choix vide (aucun médicament)
	 */
	public JCBMedicaments(ArrayList<Medicament> lesMedicaments, boolean avecChoixVide) {
		if (avecChoixVide) {
			addItem("");
		}
		for (Medicament unMedicament : lesMedicaments) {
			addItem(unMedicament.getDepotLegal() + SEPARATEUR + unMedicament.getNomCommercial());
		}
	}

	/**
	 * @return le dépôt légal du médicament choisi, ou une chaîne vide si aucun
	 */
	public String getCodeChoisi() {
		Object choix = getSelectedItem();
		if (choix == null || choix.toString().isEmpty()) {
			return "";
		}
		return choix.toString().split(SEPARATEUR)[0];
	}

	/**
	 * Sélectionne le médicament dont le dépôt légal est donné (choix vide si null).
	 */
	public void choisir(String depotLegal) {
		setSelectedIndex(0);
		if (depotLegal == null) {
			return;
		}
		for (int i = 0; i < getItemCount(); i++) {
			if (getItemAt(i).startsWith(depotLegal + SEPARATEUR)) {
				setSelectedIndex(i);
				return;
			}
		}
	}

}
