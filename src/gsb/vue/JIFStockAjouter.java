
package gsb.vue;

import gsb.modele.Stocker;
import gsb.service.MedicamentService;
import gsb.service.StockerService;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Ajout d'échantillons de médicaments au stock d'un visiteur médical.
 * Les contrôles de saisie sont faits par StockerService.ajouterEchantillons().
 */
public class JIFStockAjouter extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	protected JPanel p;
	protected JPanel pTexte;
	protected JPanel pBoutons;
	protected JTextField JTmatricule;
	protected JCBMedicaments JCBmedicament;
	protected JTextField JTquantite;
	protected JButton JBajouter;
	protected JButton JBvoirStock;
	protected MenuPrincipal fenetreContainer;

	public JIFStockAjouter(MenuPrincipal uneFenetreContainer) {
		fenetreContainer = uneFenetreContainer;
		setTitle("Ajout d'échantillons pour un visiteur");

		JTmatricule = new JTextField(6);
		JCBmedicament = new JCBMedicaments(MedicamentService.retournerCollectionDesMedicaments(), true);
		JTquantite = new JTextField(6);

		pTexte = new JPanel(new GridLayout(3, 2, 8, 6));
		pTexte.add(new JLabel("Matricule du visiteur"));  pTexte.add(JTmatricule);
		pTexte.add(new JLabel("Médicament"));             pTexte.add(JCBmedicament);
		pTexte.add(new JLabel("Nombre d'échantillons"));  pTexte.add(JTquantite);

		pBoutons = new JPanel();
		JBajouter = new JButton("Ajouter au stock");
		JBvoirStock = new JButton("Voir le stock du visiteur");
		JBajouter.addActionListener(this);
		JBvoirStock.addActionListener(this);
		pBoutons.add(JBajouter);
		pBoutons.add(JBvoirStock);

		p = new JPanel(new BorderLayout(0, 12));
		p.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		p.add(pTexte, BorderLayout.NORTH);
		p.add(pBoutons, BorderLayout.CENTER);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() == JBajouter) {
			try {
				Stocker nouveauStock = StockerService.ajouterEchantillons(JTmatricule.getText(),
						JCBmedicament.getCodeChoisi(), JTquantite.getText());
				JOptionPane.showMessageDialog(this, "Échantillons ajoutés.\n"
						+ nouveauStock.getLeVisiteur().getPrenom() + " " + nouveauStock.getLeVisiteur().getNom()
						+ " dispose maintenant de " + nouveauStock.getQuantite() + " échantillon(s) de "
						+ nouveauStock.getLeMedicament().getNomCommercial() + ".",
						"Ajout réussi", JOptionPane.INFORMATION_MESSAGE);
				JTquantite.setText("");
			} catch (Exception e) {
				// le message vient des contrôles de saisie de StockerService
				JOptionPane.showMessageDialog(this, e.getMessage(), "Saisie incorrecte", JOptionPane.ERROR_MESSAGE);
			}
		} else if (evt.getSource() == JBvoirStock) {
			JIFStockVisiteur fenetreStock = new JIFStockVisiteur();
			fenetreContainer.ouvrirFenetre(fenetreStock);
			if (!JTmatricule.getText().trim().isEmpty()) {
				fenetreStock.afficherStock(JTmatricule.getText().trim());
			}
		}
	}

}
