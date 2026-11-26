
package gsb.vue;

import gsb.modele.Medicament;

/**
 * Fiche d'un médicament (ouverte depuis la liste des médicaments).
 */
public class JIFMedicamentFiche extends JIFMedicament {

	private static final long serialVersionUID = 1L;

	public JIFMedicamentFiche(Medicament unMedicament) {
		super();
		setTitle("Fiche médicament - " + unMedicament.getNomCommercial());
		this.remplirText(unMedicament);
	}

}
