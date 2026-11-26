
package gsb.vue;

import gsb.modele.Visite;
import gsb.service.VisiteService;
import gsb.utils.DateUtils;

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
import javax.swing.table.DefaultTableModel;

/**
 * Liste des visites, filtrable par visiteur. Depuis la liste, on ouvre le
 * récapitulatif d'une visite ou on la met à jour.
 */
public class JIFVisiteListe extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	protected JPanel p;
	protected JTextField JTmatricule;
	protected JButton JBfiltrer;
	protected JButton JBtoutes;
	protected JLabel JLnombre;
	protected DefaultTableModel modele;
	protected JTable table;
	protected JTextField JTreference;
	protected JButton JBrecapitulatif;
	protected JButton JBmodifier;
	protected MenuPrincipal fenetreContainer;

	public JIFVisiteListe(MenuPrincipal uneFenetreContainer) {
		fenetreContainer = uneFenetreContainer;
		setTitle("Liste des visites");

		// filtre par visiteur
		JPanel pFiltre = new JPanel();
		JTmatricule = new JTextField(6);
		JBfiltrer = new JButton("Visites de ce visiteur");
		JBtoutes = new JButton("Toutes les visites");
		JBfiltrer.addActionListener(this);
		JBtoutes.addActionListener(this);
		JTmatricule.addActionListener(this);
		pFiltre.add(new JLabel("Matricule :"));
		pFiltre.add(JTmatricule);
		pFiltre.add(JBfiltrer);
		pFiltre.add(JBtoutes);

		// tableau des visites
		modele = new DefaultTableModel(new String[] {"Référence", "Date", "Visiteur", "Médecin", "Échantillons"}, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int ligne, int colonne) { return false; }
		};
		table = new JTable(modele);
		table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		table.getSelectionModel().addListSelectionListener(e -> {
			int ligne = table.getSelectedRow();
			if (ligne >= 0) {
				JTreference.setText(table.getValueAt(ligne, 0).toString());
			}
		});
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(720, 340));

		// actions sur la visite choisie
		JPanel pActions = new JPanel();
		JTreference = new JTextField(6);
		JBrecapitulatif = new JButton("Récapitulatif");
		JBmodifier = new JButton("Mettre à jour");
		JBrecapitulatif.addActionListener(this);
		JBmodifier.addActionListener(this);
		JLnombre = new JLabel();
		pActions.add(JLnombre);
		pActions.add(new JLabel("     Référence :"));
		pActions.add(JTreference);
		pActions.add(JBrecapitulatif);
		pActions.add(JBmodifier);

		p = new JPanel(new BorderLayout(0, 8));
		p.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
		p.add(pFiltre, BorderLayout.NORTH);
		p.add(scrollPane, BorderLayout.CENTER);
		p.add(pActions, BorderLayout.SOUTH);
		Container contentPane = getContentPane();
		contentPane.add(p);

		afficher(VisiteService.retournerCollectionDesVisites());
	}

	/**
	 * Remplit le tableau avec les visites données.
	 */
	private void afficher(ArrayList<Visite> lesVisites) {
		modele.setRowCount(0);
		for (Visite uneVisite : lesVisites) {
			modele.addRow(new Object[] {
					uneVisite.getReference(),
					DateUtils.versFormatEcran(uneVisite.getDateVisite()),
					uneVisite.getLeVisiteur().getMatricule() + " - " + uneVisite.getLeVisiteur().getNom(),
					uneVisite.getLeMedecin().getCodeMed() + " - " + uneVisite.getLeMedecin().getNom(),
					uneVisite.getLesOffres().size()});
		}
		JLnombre.setText(lesVisites.size() + " visite(s)");
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		Object source = evt.getSource();
		if (source == JBtoutes) {
			JTmatricule.setText("");
			afficher(VisiteService.retournerCollectionDesVisites());
		} else if (source == JBfiltrer || source == JTmatricule) {
			afficher(VisiteService.retournerCollectionDesVisitesDUnVisiteur(JTmatricule.getText().trim()));
		} else if (source == JBrecapitulatif) {
			Visite uneVisite = VisiteService.rechercherVisite(JTreference.getText());
			if (uneVisite != null) {
				fenetreContainer.ouvrirFenetre(new JIFVisiteRecap(uneVisite));
			} else {
				JOptionPane.showMessageDialog(this, "Choisissez une visite dans la liste.", "Aucune visite", JOptionPane.WARNING_MESSAGE);
			}
		} else if (source == JBmodifier) {
			if (JTreference.getText().trim().isEmpty()) {
				JOptionPane.showMessageDialog(this, "Choisissez une visite dans la liste.", "Aucune visite", JOptionPane.WARNING_MESSAGE);
				return;
			}
			JIFVisiteModifier fenetre = new JIFVisiteModifier();
			fenetreContainer.ouvrirFenetre(fenetre);
			fenetre.chargerVisite(JTreference.getText().trim());
		}
	}

}
