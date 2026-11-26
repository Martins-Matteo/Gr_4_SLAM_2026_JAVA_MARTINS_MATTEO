
package gsb.tests;

/**
 * Petit outil commun aux classes de test : affiche OK ou KO pour chaque vérification
 * et fait le bilan à la fin.
 */
public class Verif {

	/** Action à exécuter dont on attend qu'elle échoue (contrôle de saisie). */
	public interface Action {
		void executer() throws Exception;
	}

	private static int nbOk = 0;
	private static int nbKo = 0;

	private Verif() {

	}

	public static void titre(String unTitre) {
		System.out.println();
		System.out.println("=== " + unTitre + " ===");
	}

	/**
	 * Vérifie qu'une condition est vraie.
	 */
	public static void verifier(String libelle, boolean condition) {
		if (condition) {
			nbOk++;
			System.out.println("  OK  " + libelle);
		} else {
			nbKo++;
			System.out.println("  KO  " + libelle);
		}
	}

	/**
	 * Vérifie qu'une action est refusée avec un message contenant le texte attendu.
	 */
	public static void verifierRefus(String libelle, String messageAttendu, Action uneAction) {
		try {
			uneAction.executer();
			verifier(libelle + "  ->  aucune erreur alors qu'un refus était attendu", false);
		} catch (Exception e) {
			boolean ok = e.getMessage() != null && e.getMessage().contains(messageAttendu);
			verifier(libelle + "  ->  « " + e.getMessage() + " »", ok);
		}
	}

	public static void bilan() {
		System.out.println();
		System.out.println("BILAN : " + nbOk + " / " + (nbOk + nbKo) + " vérifications réussies"
				+ (nbKo == 0 ? "" : "  (" + nbKo + " en échec)"));
	}

}
