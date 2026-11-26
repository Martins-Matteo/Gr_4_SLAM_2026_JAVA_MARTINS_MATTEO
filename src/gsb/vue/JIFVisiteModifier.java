
package gsb.vue;

import gsb.modele.Visite;
import gsb.service.VisiteService;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 * Mise à jour d'une visite : on saisit la référence, on charge la visite,
 * on modifie les zones puis on enregistre. La référence ne peut plus être
 * changée une fois la visite chargée.
 */
public class JIFVisiteModifier extends JIFVisite implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton JBcharger;
	private JButton JBenregistrer;
	private JButton JBautre;

	public JIFVisiteModifier() {
		super();
		setTitle("Mise à jour d'une visite");
		JBcharger = new JButton("Charger la visite");
		JBenregistrer = new JButton("Enregistrer les modifications");
		JBautre = new JButton("Autre visite");
		JBcharger.addActionListener(this);
		JBenregistrer.addActionListener(this);
		JBautre.addActionListener(this);
		JTreference.addActionListener(this);   // la touche Entrée charge aussi la visite
		pBoutons.add(JBcharger);
		pBoutons.add(JBenregistrer);
		pBoutons.add(JBautre);
		modeRecherche();
	}

	/** Seule la référence est saisissable tant qu'aucune visite n'est chargée. */
	private void modeRecherche() {
		viderText();
		JTreference.setEditable(true);
		JBcharger.setEnabled(true);
		JBenregistrer.setEnabled(false);
	}

	/** Une visite est chargée : la référence est figée, les autres zones sont modifiables. */
	private void modeModification(Visite uneVisite) {
		remplirText(uneVisite);
		JTreference.setEditable(false);
		JBcharger.setEnabled(false);
		JBenregistrer.setEnabled(true);
	}

	/**
	 * Charge directement une visite (utilisé depuis la liste des visites).
	 */
	public void chargerVisite(String uneReference) {
		Visite uneVisite = VisiteService.rechercherVisite(uneReference);
		if (uneVisite == null) {
			JOptionPane.showMessageDialog(this, "Aucune visite ne correspond à la référence « " + uneReference + " ».",
					"Visite introuvable", JOptionPane.WARNING_MESSAGE);
			return;
		}
		modeModification(uneVisite);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		Object source = evt.getSource();
		if (source == JBautre) {
			modeRecherche();
		} else if (source == JBcharger || (source == JTreference && JTreference.isEditable())) {
			chargerVisite(JTreference.getText().trim());
		} else if (source == JBenregistrer) {
			try {
				Visite modifiee = VisiteService.modifierVisite(
						JTreference.getText(), JTdate.getText(), JTcommentaire.getText(),
						JTmatricule.getText(), JTcodeMedecin.getText(),
						JCBmedicament1.getCodeChoisi(), JTquantite1.getText(),
						JCBmedicament2.getCodeChoisi(), JTquantite2.getText());
				JOptionPane.showMessageDialog(this, "La visite " + modifiee.getReference() + " a été mise à jour.",
						"Mise à jour réussie", JOptionPane.INFORMATION_MESSAGE);
			} catch (Exception e) {
				JOptionPane.showMessageDialog(this, e.getMessage(), "Saisie incorrecte", JOptionPane.ERROR_MESSAGE);
			}
		}
	}

}
