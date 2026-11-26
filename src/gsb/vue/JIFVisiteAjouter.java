
package gsb.vue;

import gsb.modele.Visite;
import gsb.service.VisiteService;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import javax.swing.JButton;
import javax.swing.JOptionPane;

/**
 * Ajout d'une visite.
 *
 * Contrôles demandés par l'annexe (faits dans VisiteService.creerVisite) :
 * - la référence ne doit pas déjà exister dans la base de données ;
 * - le matricule du visiteur doit exister ;
 * - le médecin doit exister.
 * S'y ajoutent les contrôles de format : date, longueur des zones, échantillons offerts.
 */
public class JIFVisiteAjouter extends JIFVisite implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JButton JBenregistrer;
	private JButton JBeffacer;

	public JIFVisiteAjouter() {
		super();
		setTitle("Ajout d'une visite");
		JBenregistrer = new JButton("Enregistrer la visite");
		JBeffacer = new JButton("Effacer");
		JBenregistrer.addActionListener(this);
		JBeffacer.addActionListener(this);
		pBoutons.add(JBenregistrer);
		pBoutons.add(JBeffacer);
		dateDuJour();
	}

	/** La date du jour est proposée par défaut : c'est le cas le plus fréquent. */
	private void dateDuJour() {
		JTdate.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() == JBeffacer) {
			viderText();
			dateDuJour();
			return;
		}
		try {
			Visite nouvelleVisite = VisiteService.creerVisite(
					JTreference.getText(), JTdate.getText(), JTcommentaire.getText(),
					JTmatricule.getText(), JTcodeMedecin.getText(),
					JCBmedicament1.getCodeChoisi(), JTquantite1.getText(),
					JCBmedicament2.getCodeChoisi(), JTquantite2.getText());
			JOptionPane.showMessageDialog(this, "La visite " + nouvelleVisite.getReference() + " a été enregistrée.",
					"Enregistrement réussi", JOptionPane.INFORMATION_MESSAGE);
			viderText();
			dateDuJour();
		} catch (Exception e) {
			// le message vient des contrôles de saisie de VisiteService
			JOptionPane.showMessageDialog(this, e.getMessage(), "Saisie incorrecte", JOptionPane.ERROR_MESSAGE);
		}
	}

}
