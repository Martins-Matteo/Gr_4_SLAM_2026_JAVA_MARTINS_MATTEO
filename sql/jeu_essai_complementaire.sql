-- =====================================================================
--  GSB - Jeu d'essai complémentaire (à exécuter APRÈS GSB.sql)
--
--  Le script fourni laisse la table STOCK vide et aucune visite ne
--  comporte d'échantillons offerts. Ce script ajoute des données pour
--  pouvoir tester et présenter les écrans de stock et de visites.
--
--  Attention : il commence par vider la table STOCK.
-- =====================================================================
USE GSB;

-- ---------------------------------------------------------------------
-- Stock d'échantillons de quatre visiteurs
-- ---------------------------------------------------------------------
DELETE FROM STOCK;

INSERT INTO STOCK (MED_DEPOTLEGAL, MATRICULE, STOCK) VALUES
  ('AMOX45',   'a131', 12),
  ('ADIMOL9',  'a131',  5),
  ('DOLRIL7',  'a131', 20),
  ('TROXT21',  'a131',  8),
  ('AMOPIL7',  'a17',  10),
  ('BITALV',   'a17',   4),
  ('EVILR7',   'b13',   6),
  ('JOVAI8',   'b13',  15),
  ('APATOUX22','d13',   9),
  ('AMOX45',   'd13',   3);

-- ---------------------------------------------------------------------
-- Échantillons offerts lors de quelques visites existantes
-- (au plus deux médicaments par visite : colonnes MED_OFFERT_1 et _2)
-- ---------------------------------------------------------------------
UPDATE VISITE SET COMMENTAIRE = 'Présentation de la gamme antibiotiques',
       MED_OFFERT_1 = 'AMOX45',  QUANTITE_MED_1 = 3,
       MED_OFFERT_2 = 'ADIMOL9', QUANTITE_MED_2 = 2
 WHERE REFERENCE = 'v0004';

UPDATE VISITE SET COMMENTAIRE = 'Médecin intéressé par les antalgiques',
       MED_OFFERT_1 = 'DOLRIL7', QUANTITE_MED_1 = 5
 WHERE REFERENCE = 'v0005';

UPDATE VISITE SET COMMENTAIRE = 'Suivi de la visite précédente',
       MED_OFFERT_1 = 'BITALV',  QUANTITE_MED_1 = 2,
       MED_OFFERT_2 = 'DOLRIL7', QUANTITE_MED_2 = 1
 WHERE REFERENCE = 'v0010';

UPDATE VISITE SET COMMENTAIRE = 'Présentation des nouveautés',
       MED_OFFERT_1 = 'JOVAI8',  QUANTITE_MED_1 = 4
 WHERE REFERENCE = 'v0022';

-- vérification
SELECT MATRICULE, COUNT(*) AS NB_MEDICAMENTS, SUM(STOCK) AS NB_ECHANTILLONS FROM STOCK GROUP BY MATRICULE;
SELECT REFERENCE, MED_OFFERT_1, QUANTITE_MED_1, MED_OFFERT_2, QUANTITE_MED_2 FROM VISITE WHERE MED_OFFERT_1 IS NOT NULL;
