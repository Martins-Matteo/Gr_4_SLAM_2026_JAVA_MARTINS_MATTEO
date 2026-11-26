
package gsb.vue;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JDesktopPane;
import javax.swing.JFrame;
import javax.swing.JInternalFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;

/**
 * Fenêtre principale de l'application : barre de menus et bureau
 * dans lequel s'ouvrent les sous-fenêtres (JInternalFrame).
 *
 * Évolutions par rapport à la version fournie :
 * - ajout des options Médicaments (liste, stock, ajout d'échantillons) et Visites
 *   (liste et récapitulatif, ajout, mise à jour) ;
 * - correction : l'option « Consultation Visite » n'avait pas d'écouteur
 *   (copier-coller de mE1 à la place de mA1) et ne réagissait pas au clic ;
 * - fenêtres agrandies pour afficher les tableaux.
 */
public class MenuPrincipal extends JFrame implements ActionListener {

	/**
	 * Commentaire pour <code>serialVersionUID</code>
	 */
	private static final long serialVersionUID = 2591453837113855452L;

	protected JInternalFrame myJInternalFrame;
	protected JDesktopPane desktopPane;
	protected JMenuBar mbar;
	protected JMenu mMedecins;
	protected JMenu mMedicaments;
	protected JMenu mVisites;

	public MenuPrincipal() {

		myJInternalFrame = new JInternalFrame(); // pour affichage d'une seule
													// JInternalFrame a la fois
		desktopPane = new JDesktopPane();
		desktopPane.setBackground(Color.gray);
		JPanel contentPane = (JPanel) this.getContentPane();
		contentPane.add(desktopPane, BorderLayout.CENTER);

		setTitle("GSB - Gestion des visites");
		setSize(900, 650);
		setLocationRelativeTo(null);   // fenetre centree a l'ecran

		// Ajout d'une barre de menus a la fenetre
		mbar = new JMenuBar();

		mMedecins = new JMenu("Medecins");
		ajouterOption(mMedecins, "Consultation Medecin");
		ajouterOption(mMedecins, "Liste Medecins");

		mMedicaments = new JMenu("Medicaments");
		ajouterOption(mMedicaments, "Consultation Medicament");
		ajouterOption(mMedicaments, "Liste Medicaments");
		mMedicaments.addSeparator();
		ajouterOption(mMedicaments, "Stock d'un visiteur");
		ajouterOption(mMedicaments, "Ajout d'echantillons");

		mVisites = new JMenu("Visites");
		ajouterOption(mVisites, "Consultation Visite");
		ajouterOption(mVisites, "Ajout Visite");
		ajouterOption(mVisites, "Mise a jour Visite");

		mbar.add(mMedecins);
		mbar.add(mMedicaments);
		mbar.add(mVisites);
		setJMenuBar(mbar);
		this.setVisible(true);
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
	}

	/**
	 * Crée une option de menu et installe l'écouteur d'action.
	 * Regrouper la création ici évite l'erreur de la version fournie
	 * (écouteur installé sur la mauvaise option).
	 */
	private void ajouterOption(JMenu unMenu, String libelle) {
		JMenuItem option = new JMenuItem(libelle);
		option.addActionListener(this); // installation d'un ecouteur d'action
		unMenu.add(option);
	}

	@Override
	public void actionPerformed(ActionEvent evt) {
		if (evt.getSource() instanceof JMenuItem) {
			String ChoixOption = evt.getActionCommand();

			switch (ChoixOption) {
				// --- medecins (version fournie)
				case "Consultation Medecin":    ouvrirFenetre(new JIFMedecinCons()); break;
				case "Liste Medecins":          ouvrirFenetre(new JIFMedecinListeDic(this)); break;
				// --- medicaments
				case "Consultation Medicament": ouvrirFenetre(new JIFMedicamentCons()); break;
				case "Liste Medicaments":       ouvrirFenetre(new JIFMedicamentListe(this)); break;
				case "Stock d'un visiteur":     ouvrirFenetre(new JIFStockVisiteur()); break;
				case "Ajout d'echantillons":    ouvrirFenetre(new JIFStockAjouter(this)); break;
				// --- visites
				case "Consultation Visite":     ouvrirFenetre(new JIFVisiteListe(this)); break;
				case "Ajout Visite":            ouvrirFenetre(new JIFVisiteAjouter()); break;
				case "Mise a jour Visite":      ouvrirFenetre(new JIFVisiteModifier()); break;
				default: break;
			}
		}

	}

	public void ouvrirFenetre(JInternalFrame uneFenetre) {
		myJInternalFrame.dispose(); // si une fenetre etait deja affichee, elle
									// est liberee
		myJInternalFrame = uneFenetre;
		myJInternalFrame.setVisible(true);
		myJInternalFrame.setResizable(true);
		myJInternalFrame.setMaximizable(true);
		myJInternalFrame.setClosable(true);
		myJInternalFrame.setSize(860, 560);
		desktopPane.add(myJInternalFrame);
	}

}
