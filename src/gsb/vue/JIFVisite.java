
package gsb.vue;

import gsb.modele.Offrir;
import gsb.modele.Visite;
import gsb.service.MedicamentService;
import gsb.utils.DateUtils;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.FlowLayout;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

/**
 * Fenêtre de base des visites : contient les zones de saisie communes
 * à l'ajout et à la modification d'une visite (même principe que JIFMedecin).
 */
public class JIFVisite extends JInternalFrame {

	private static final long serialVersionUID = 1L;
	protected JPanel p;
	protected JPanel pTexte;
	protected JPanel pBoutons;

	protected JTextField JTreference;
	protected JTextField JTdate;
	protected JTextField JTcommentaire;
	protected JTextField JTmatricule;
	protected JTextField JTcodeMedecin;
	protected JCBMedicaments JCBmedicament1;
	protected JTextField JTquantite1;
	protected JCBMedicaments JCBmedicament2;
	protected JTextField JTquantite2;

	public JIFVisite() {
		p = new JPanel(new BorderLayout(0, 10));   // panneau principal de la fenetre
		pTexte = new JPanel(new GridLayout(7, 2, 8, 6));
		pBoutons = new JPanel();                    // panneau supportant les boutons

		JTreference = new JTextField(6);
		JTdate = new JTextField(10);
		JTcommentaire = new JTextField(30);
		JTmatricule = new JTextField(6);
		JTcodeMedecin = new JTextField(6);
		// les deux listes de médicaments partagent la même collection (une seule lecture en base)
		java.util.ArrayList<gsb.modele.Medicament> lesMedicaments = MedicamentService.retournerCollectionDesMedicaments();
		JCBmedicament1 = new JCBMedicaments(lesMedicaments, true);
		JCBmedicament2 = new JCBMedicaments(lesMedicaments, true);
		JTquantite1 = new JTextField(4);
		JTquantite2 = new JTextField(4);

		pTexte.add(new JLabel("Référence (5 caractères max.)"));  pTexte.add(JTreference);
		pTexte.add(new JLabel("Date de la visite (JJ/MM/AAAA)")); pTexte.add(JTdate);
		pTexte.add(new JLabel("Commentaire"));                    pTexte.add(JTcommentaire);
		pTexte.add(new JLabel("Matricule du visiteur"));          pTexte.add(JTmatricule);
		pTexte.add(new JLabel("Code du médecin"));                pTexte.add(JTcodeMedecin);
		pTexte.add(new JLabel("Échantillon offert 1"));           pTexte.add(ligneOffre(JCBmedicament1, JTquantite1));
		pTexte.add(new JLabel("Échantillon offert 2"));           pTexte.add(ligneOffre(JCBmedicament2, JTquantite2));

		// mise en forme de la fenetre
		p.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
		p.add(pTexte, BorderLayout.NORTH);
		p.add(pBoutons, BorderLayout.CENTER);
		Container contentPane = getContentPane();
		contentPane.add(p);
	}

	/**
	 * @return une ligne contenant la liste des médicaments et la zone de quantité
	 */
	private JPanel ligneOffre(JCBMedicaments liste, JTextField quantite) {
		JPanel ligne = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
		ligne.add(liste);
		ligne.add(new JLabel("   quantité "));
		ligne.add(quantite);
		return ligne;
	}

	public void remplirText(Visite uneVisite)
	{  // methode qui permet de remplir les zones de texte a partir de la visite passee en parametre
		JTreference.setText(uneVisite.getReference());
		JTdate.setText(DateUtils.versFormatEcran(uneVisite.getDateVisite()));
		JTcommentaire.setText(uneVisite.getCommentaire());
		JTmatricule.setText(uneVisite.getLeVisiteur().getMatricule());
		JTcodeMedecin.setText(uneVisite.getLeMedecin().getCodeMed());
		remplirOffre(uneVisite.getOffre(0), JCBmedicament1, JTquantite1);
		remplirOffre(uneVisite.getOffre(1), JCBmedicament2, JTquantite2);
	}

	private void remplirOffre(Offrir uneOffre, JCBMedicaments liste, JTextField quantite) {
		if (uneOffre == null) {
			liste.choisir(null);
			quantite.setText("");
		} else {
			liste.choisir(uneOffre.getLeMedicament().getDepotLegal());
			quantite.setText(String.valueOf(uneOffre.getQuantite()));
		}
	}

	public void viderText()
	{  // methode qui permet de vider les zones de texte
		JTreference.setText("");
		JTdate.setText("");
		JTcommentaire.setText("");
		JTmatricule.setText("");
		JTcodeMedecin.setText("");
		JCBmedicament1.choisir(null);
		JTquantite1.setText("");
		JCBmedicament2.choisir(null);
		JTquantite2.setText("");
	}

}
