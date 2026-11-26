
package gsb.vue;

import gsb.modele.Medecin;
import gsb.modele.Offrir;
import gsb.modele.Visite;
import gsb.modele.Visiteur;
import gsb.utils.DateUtils;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 * Récapitulatif d'une visite, en lecture seule : la visite, le visiteur,
 * le médecin et les échantillons offerts.
 */
public class JIFVisiteRecap extends JInternalFrame {

	private static final long serialVersionUID = 1L;

	public JIFVisiteRecap(Visite uneVisite) {
		setTitle("Récapitulatif de la visite " + uneVisite.getReference());
		Visiteur leVisiteur = uneVisite.getLeVisiteur();
		Medecin leMedecin = uneVisite.getLeMedecin();

		JPanel pVisite = bloc("Visite", new String[][] {
			{"Référence", uneVisite.getReference()},
			{"Date", DateUtils.versFormatEcran(uneVisite.getDateVisite())},
			{"Commentaire", uneVisite.getCommentaire() == null || uneVisite.getCommentaire().isEmpty() ? "(aucun)" : uneVisite.getCommentaire()}});

		JPanel pVisiteur = bloc("Visiteur médical", new String[][] {
			{"Matricule", leVisiteur.getMatricule()},
			{"Nom", leVisiteur.getPrenom() + " " + leVisiteur.getNom()},
			{"Unité", leVisiteur.getNomUnite()}});

		JPanel pMedecin = bloc("Médecin visité", new String[][] {
			{"Code", leMedecin.getCodeMed()},
			{"Nom", leMedecin.getPrenom() + " " + leMedecin.getNom()},
			{"Spécialité", leMedecin.getSpecialite()},
			{"Adresse", leMedecin.getAdresse() + ", " + leMedecin.getLaLocalite().getCodePostal()
					+ " " + leMedecin.getLaLocalite().getVille()}});

		// échantillons offerts
		DefaultTableModel modele = new DefaultTableModel(new String[] {"Dépôt légal", "Médicament", "Quantité"}, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int ligne, int colonne) { return false; }
		};
		for (Offrir uneOffre : uneVisite.getLesOffres()) {
			modele.addRow(new Object[] {uneOffre.getLeMedicament().getDepotLegal(),
					uneOffre.getLeMedicament().getNomCommercial(), uneOffre.getQuantite()});
		}
		JPanel pOffres = new JPanel(new BorderLayout());
		pOffres.setBorder(BorderFactory.createTitledBorder("Échantillons offerts"));
		if (uneVisite.getLesOffres().isEmpty()) {
			pOffres.add(new JLabel("  Aucun échantillon offert lors de cette visite."));
		} else {
			JScrollPane scroll = new JScrollPane(new JTable(modele));
			scroll.setPreferredSize(new Dimension(500, 70));
			pOffres.add(scroll);
		}

		JPanel pMilieu = new JPanel(new GridLayout(1, 2, 8, 0));
		pMilieu.add(pVisiteur);
		pMilieu.add(pMedecin);

		// les blocs sont empilés en haut de la fenêtre, sans être étirés
		JPanel pBlocs = new JPanel();
		pBlocs.setLayout(new BoxLayout(pBlocs, BoxLayout.Y_AXIS));
		pBlocs.add(pVisite);
		pBlocs.add(Box.createVerticalStrut(8));
		pBlocs.add(pMilieu);
		pBlocs.add(Box.createVerticalStrut(8));
		pBlocs.add(pOffres);

		JPanel p = new JPanel(new BorderLayout());
		p.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
		p.add(pBlocs, BorderLayout.NORTH);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * @return un bloc encadré présentant des couples libellé / valeur
	 */
	private JPanel bloc(String titre, String[][] lignes) {
		JPanel bloc = new JPanel(new GridLayout(lignes.length, 2, 6, 4));
		bloc.setBorder(BorderFactory.createTitledBorder(titre));
		for (String[] ligne : lignes) {
			JLabel libelle = new JLabel(ligne[0]);
			bloc.add(libelle);
			bloc.add(new JLabel(ligne[1] == null ? "" : ligne[1]));
		}
		return bloc;
	}

}
