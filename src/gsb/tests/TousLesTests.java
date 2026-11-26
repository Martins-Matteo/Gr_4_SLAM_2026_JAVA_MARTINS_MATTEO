
package gsb.tests;

/**
 * Lance tous les tests de l'application et affiche un bilan global.
 * Prérequis : la base GSB est installée (script GSB.sql) et le serveur MySQL est démarré.
 */
public class TousLesTests {

	public static void main(String[] args) {
		System.out.println("Tests de l'application GSB - gestion des visites");
		LocaliteDaoTest.executer();
		MedecinDaoTest.executer();
		MedicamentDaoTest.executer();
		VisiteurDaoTest.executer();
		VisiteDaoTest.executer();
		StockerDaoTest.executer();
		MedecinServiceTest.executer();
		AutresServicesTest.executer();
		VisiteServiceTest.executer();
		StockerServiceTest.executer();
		Verif.bilan();
	}

}
