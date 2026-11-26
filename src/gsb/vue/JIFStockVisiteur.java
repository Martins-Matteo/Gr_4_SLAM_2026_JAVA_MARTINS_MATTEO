
package gsb.vue;

import gsb.modele.Stocker;
import gsb.modele.Visiteur;
import gsb.service.StockerService;
import gsb.service.VisiteurService;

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
import javax.swing.table.DefaultTableModel;

/**
 * Stock des échantillons de médicaments détenus par un visiteur.
 */
public class JIFStockVisiteur extends JInternalFrame implements ActionListener {

	private static final long serialVersionUID = 1L;

	protected JPanel p;
	protected JPanel pRecherche;
	protected JTextField JTmatricule;
	protected JButton JBafficher;
	protected JLabel JLvisiteur;
	protected JLabel JLtotal;
	protected DefaultTableModel modele;
	protected JTable table;

	public JIFStockVisiteur() {
		setTitle("Stock d'échantillons d'un visiteur");

		pRecherche = new JPanel();
		JTmatricule = new JTextField(6);
		JBafficher = new JButton("Afficher le stock");
		JBafficher.addActionListener(this);
		JTmatricule.addActionListener(this);   // la touche Entrée lance aussi la recherche
		pRecherche.add(new JLabel("Matricule du visiteur :"));
		pRecherche.add(JTmatricule);
		pRecherche.add(JBafficher);

		modele = new DefaultTableModel(new String[] {"Dépôt légal", "Médicament", "Quantité en stock"}, 0) {
			private static final long serialVersionUID = 1L;
			@Override
			public boolean isCellEditable(int ligne, int colonne) { return false; }
		};
		table = new JTable(modele);
		JScrollPane scrollPane = new JScrollPane(table);
		scrollPane.setPreferredSize(new Dimension(600, 300));

		JLvisiteur = new JLabel(" ");
		JLtotal = new JLabel(" ");
		JPanel pInfos = new JPanel(new BorderLayout());
		pInfos.add(JLvisiteur, BorderLayout.WEST);
		pInfos.add(JLtotal, BorderLayout.EAST);

		p = new JPanel(new BorderLayout(0, 8));
		p.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
		p.add(pRecherche, BorderLayout.NORTH);
		p.add(scrollPane, BorderLayout.CENTER);
		p.add(pInfos, BorderLayout.SOUTH);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * Affiche le stock du visiteur dont le matricule est donné (utilisé aussi depuis l'écran d'ajout).
	 */
	public void afficherStock(String unMatricule) {
		JTmatricule.setText(unMatricule);
		modele.setRowCount(0);
		JLtotal.setText(" ");
		Visiteur leVisiteur = VisiteurService.rechercherVisiteur(unMatricule);
		if (leVisiteur == null) {
			JLvisiteur.setText(" ");
			JOptionPane.showMessageDialog(this, "Le matricule visiteur « " + unMatricule + " » n'existe pas.",
					"Visiteur introuvable", JOptionPane.WARNING_MESSAGE);
			return;
		}
		JLvisiteur.setText("Visiteur : " + leVisiteur.getPrenom() + " " + leVisiteur.getNom());
		ArrayList<Stocker> lesStocks = StockerService.retournerStocksDUnVisiteur(leVisiteur.getMatricule());
		int total = 0;
		for (Stocker unStock : lesStocks) {
			modele.addRow(new Object[] {unStock.getLeMedicament().getDepotLegal(),
					unStock.getLeMedicament().getNomCommercial(), unStock.getQuantite()});
			total = total + unStock.getQuantite();
		}
		JLtotal.setText(lesStocks.isEmpty() ? "Aucun échantillon en stock"
				: lesStocks.size() + " médicament(s), " + total + " échantillon(s) au total");
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		afficherStock(JTmatricule.getText().trim());
	}

}
