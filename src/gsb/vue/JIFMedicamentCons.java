
package gsb.vue;

import gsb.modele.Medicament;
import gsb.service.MedicamentService;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JLabel;

/**
 * Consultation des médicaments un par un (même principe que JIFMedecinCons).
 */
public class JIFMedicamentCons extends JIFMedicament implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton premier;
	private JButton suivant;
	private JButton precedent;
	private JButton dernier;
	private JLabel JLposition;
	private ArrayList<Medicament> lesMedicaments;
	private int indiceEnCours;

	public JIFMedicamentCons() {
		super();
		premier = new JButton("Premier");
		precedent = new JButton("Précédent");
		JLposition = new JLabel();
		suivant = new JButton("Suivant");
		dernier = new JButton("Dernier");
		pBoutons.add(premier);
		pBoutons.add(precedent);
		pBoutons.add(JLposition);
		pBoutons.add(suivant);
		pBoutons.add(dernier);
		// declaration des sources d'evenements
		premier.addActionListener(this);
		suivant.addActionListener(this);
		precedent.addActionListener(this);
		dernier.addActionListener(this);
		setTitle("Consultation des médicaments");

		// recuperation des medicaments, tries par nom commercial
		lesMedicaments = MedicamentService.retournerCollectionDesMedicaments();
		indiceEnCours = 0;
		afficher();
	}

	/**
	 * Affiche le médicament de rang indiceEnCours et sa position dans la liste.
	 */
	private void afficher() {
		if (lesMedicaments.isEmpty()) {
			JLposition.setText("aucun médicament");
			return;
		}
		remplirText(lesMedicaments.get(indiceEnCours));
		JLposition.setText((indiceEnCours + 1) + " / " + lesMedicaments.size());
	}

	public void actionPerformed(ActionEvent evt) {
		if (lesMedicaments.isEmpty()) return;
		Object source = evt.getSource();
		if (source == premier) {
			indiceEnCours = 0;
		} else if (source == dernier) {
			indiceEnCours = lesMedicaments.size() - 1;
		} else if (source == precedent && indiceEnCours > 0) {
			indiceEnCours = indiceEnCours - 1;
		} else if (source == suivant && indiceEnCours < lesMedicaments.size() - 1) {
			indiceEnCours = indiceEnCours + 1;
		}
		afficher();
	} // fin actionPerformed

}
