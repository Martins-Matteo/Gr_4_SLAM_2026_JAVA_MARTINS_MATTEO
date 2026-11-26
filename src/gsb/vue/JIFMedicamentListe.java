
package gsb.vue;

import gsb.modele.Medicament;
import gsb.service.MedicamentService;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/**
 * Liste des médicaments (même principe que JIFMedecinListeCol).
 * Cliquer sur une ligne recopie son dépôt légal dans la zone de saisie,
 * puis le bouton ouvre la fiche du médicament.
 */
public class JIFMedicamentListe extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	private ArrayList<Medicament> lesMedicaments;

	protected JPanel p;
	protected JScrollPane scrollPane;
	protected JPanel pSaisie;
	protected JTable table;
	protected JTextField JTdepotLegal;
	protected JButton JBafficherFiche;
	protected MenuPrincipal fenetreContainer;

	public JIFMedicamentListe(MenuPrincipal uneFenetreContainer) {
		fenetreContainer = uneFenetreContainer;
		setTitle("Liste des médicaments");

		// recuperation des medicaments dans la collection
		lesMedicaments = MedicamentService.retournerCollectionDesMedicaments();

		int i = 0;
		String[][] data = new String[lesMedicaments.size()][3];
		for (Medicament unMedicament : lesMedicaments) {
			data[i][0] = unMedicament.getDepotLegal();
			data[i][1] = unMedicament.getNomCommercial();
			data[i][2] = unMedicament.getLibelleFamille();
			i++;
		}
		String[] columnNames = {"Dépôt légal", "Nom commercial", "Famille"};
		table = new JTable(data, columnNames);
		table.setDefaultEditor(Object.class, null);   // tableau en lecture seule
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.getColumnModel().getColumn(0).setPreferredWidth(90);
		table.getColumnModel().getColumn(1).setPreferredWidth(150);
		table.getColumnModel().getColumn(2).setPreferredWidth(420);
		// un clic sur une ligne recopie le dépôt légal dans la zone de saisie
		table.getSelectionModel().addListSelectionListener(e -> {
			int ligne = table.getSelectedRow();
			if (ligne >= 0) {
				JTdepotLegal.setText(table.getValueAt(ligne, 0).toString());
			}
		});

		p = new JPanel(new BorderLayout(0, 8));   // panneau principal de la fenetre
		p.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
		scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(700, 380));
		p.add(scrollPane, BorderLayout.CENTER);

		pSaisie = new JPanel();
		JTdepotLegal = new JTextField(12);
		JBafficherFiche = new JButton("Afficher la fiche du médicament");
		JBafficherFiche.addActionListener(this);
		pSaisie.add(new JLabel("Dépôt légal :"));
		pSaisie.add(JTdepotLegal);
		pSaisie.add(JBafficherFiche);
		p.add(pSaisie, BorderLayout.SOUTH);

		// mise en forme de la fenetre
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() == JBafficherFiche) {
			Medicament unMedicament = MedicamentService.rechercherMedicament(JTdepotLegal.getText());
			if (unMedicament != null) {
				fenetreContainer.ouvrirFenetre(new JIFMedicamentFiche(unMedicament));
			} else {
				JOptionPane.showMessageDialog(this, "Aucun médicament ne correspond au dépôt légal « " + JTdepotLegal.getText() + " ».",
						"Médicament introuvable", JOptionPane.WARNING_MESSAGE);
			}
		}
	}

}
