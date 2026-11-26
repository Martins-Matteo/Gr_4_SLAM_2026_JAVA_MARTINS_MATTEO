
package gsb.vue;

import gsb.modele.Medicament;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Fenêtre de base des médicaments : contient les zones d'affichage communes
 * à la fiche et à la consultation (même principe que JIFMedecin).
 * Les zones sont en lecture seule : l'application ne modifie pas le catalogue.
 */
public class JIFMedicament extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	protected JPanel p;
	protected JPanel pTexte;
	protected JPanel pDescriptions;
	protected JPanel pBoutons;

	protected JTextField JTdepotLegal;
	protected JTextField JTnomCommercial;
	protected JTextField JTcodeFamille;
	protected JTextField JTlibelleFamille;
	protected JTextField JTprixEchantillon;
	protected JTextArea JTAcomposition;
	protected JTextArea JTAeffets;
	protected JTextArea JTAcontreIndic;

	public JIFMedicament() {
		p = new JPanel(new BorderLayout());   // panneau principal de la fenetre
		pTexte = new JPanel(new GridLayout(5, 2, 5, 3));
		pDescriptions = new JPanel(new GridLayout(3, 1, 0, 5));
		pBoutons = new JPanel();              // panneau supportant les boutons

		JTdepotLegal = creerZone();
		JTnomCommercial = creerZone();
		JTcodeFamille = creerZone();
		JTlibelleFamille = creerZone();
		JTprixEchantillon = creerZone();

		pTexte.add(new JLabel("Dépôt légal"));          pTexte.add(JTdepotLegal);
		pTexte.add(new JLabel("Nom commercial"));       pTexte.add(JTnomCommercial);
		pTexte.add(new JLabel("Code famille"));         pTexte.add(JTcodeFamille);
		pTexte.add(new JLabel("Famille"));              pTexte.add(JTlibelleFamille);
		pTexte.add(new JLabel("Prix de l'échantillon")); pTexte.add(JTprixEchantillon);

		JTAcomposition = creerZoneTexte();
		JTAeffets = creerZoneTexte();
		JTAcontreIndic = creerZoneTexte();
		pDescriptions.add(encadrer(JTAcomposition, "Composition"));
		pDescriptions.add(encadrer(JTAeffets, "Effets"));
		pDescriptions.add(encadrer(JTAcontreIndic, "Contre-indications"));

		// mise en forme de la fenetre
		p.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
		p.add(pTexte, BorderLayout.NORTH);
		p.add(pDescriptions, BorderLayout.CENTER);
		p.add(pBoutons, BorderLayout.SOUTH);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	private JTextField creerZone() {
		JTextField zone = new JTextField();
		zone.setEditable(false);
		return zone;
	}

	private JTextArea creerZoneTexte() {
		JTextArea zone = new JTextArea(3, 40);
		zone.setEditable(false);
		zone.setLineWrap(true);
		zone.setWrapStyleWord(true);
		return zone;
	}

	private JScrollPane encadrer(JTextArea zone, String titre) {
		JScrollPane cadre = new JScrollPane(zone);
		cadre.setBorder(BorderFactory.createTitledBorder(titre));
		return cadre;
	}

	public void remplirText(Medicament unMedicament)
	{  // methode qui permet de remplir les zones de texte a partir des valeurs passees en parametres
		JTdepotLegal.setText(unMedicament.getDepotLegal());
		JTnomCommercial.setText(unMedicament.getNomCommercial());
		JTcodeFamille.setText(unMedicament.getCodeFamille());
		JTlibelleFamille.setText(unMedicament.getLibelleFamille());
		// le prix n'est pas renseigné dans le jeu d'essai : on affiche « non renseigné » plutôt que 0
		JTprixEchantillon.setText(unMedicament.getPrixEchantillon() > 0
				? String.format("%.2f €", unMedicament.getPrixEchantillon()) : "non renseigné");
		JTAcomposition.setText(unMedicament.getComposition());
		JTAeffets.setText(unMedicament.getEffets());
		JTAcontreIndic.setText(unMedicament.getContreIndic());
		// on revient en haut des zones de texte longues
		JTAcomposition.setCaretPosition(0);
		JTAeffets.setCaretPosition(0);
		JTAcontreIndic.setCaretPosition(0);
	}

	public void viderText()
	{  // methode qui permet de vider les zones de texte
		JTdepotLegal.setText("");
		JTnomCommercial.setText("");
		JTcodeFamille.setText("");
		JTlibelleFamille.setText("");
		JTprixEchantillon.setText("");
		JTAcomposition.setText("");
		JTAeffets.setText("");
		JTAcontreIndic.setText("");
	}

}
