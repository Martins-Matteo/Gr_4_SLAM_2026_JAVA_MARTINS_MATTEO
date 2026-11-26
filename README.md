# GSB – Gestion des visites (application Java)

Application de bureau Java (Swing) du laboratoire Galaxy Swiss Bourdin : consultation des médecins et des
médicaments, stock d'échantillons des visiteurs médicaux, enregistrement et mise à jour des visites avec les
échantillons offerts.

Projet réalisé par **Mattéo Martins** – BTS SIO option SLAM, groupe 4 – Lycée Notre-Dame de la Paix, Ploemeur.

## Technologies

- Java 17, interface Swing (JFrame + JInternalFrame)
- JDBC avec le pilote `lib/mysql-connector-j-9.4.0.jar` (requêtes préparées)
- Base MySQL / MariaDB `GSB`

## Organisation du code (`src/gsb`)

| Package | Rôle |
|---|---|
| `modele` | Objets métier : Medecin, Medicament, Visiteur, Visite, Offrir, Stocker, Localite |
| `modele.dao` | Accès à la base : requêtes SQL et transformation des lignes en objets |
| `service` | Règles de gestion et contrôles de saisie |
| `vue` | Fenêtres de l'application (MenuPrincipal et sous-fenêtres JIF…) |
| `tests` | Programmes de test ; `TousLesTests` lance l'ensemble (82 vérifications) |
| `utils` | Outils communs : validation, conversion des dates |

## Installation

1. Importer `GSB.sql` (fourni avec le sujet) puis `sql/jeu_essai_complementaire.sql` dans la base `GSB`.
2. Importer le dossier dans Eclipse : *File → Import → Existing Projects into Workspace*.
3. Adapter si besoin l'adresse du serveur, le compte et le mot de passe dans `gsb.modele.dao.ConnexionMySql`.
4. Lancer `gsb.tests.TousLesTests` pour vérifier l'installation, puis `gsb.tests.Application` pour ouvrir l'application.
