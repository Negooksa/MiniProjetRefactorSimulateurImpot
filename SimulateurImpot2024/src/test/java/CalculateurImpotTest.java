import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import com.kerware.simulateur.SituationFamiliale;

import simulateurrefactor.AdaptateurCodeReusine;
import simulateurrefactor.ICalculateurImpot;

class CalculateurImpotTest {

    private ICalculateurImpot createCalc() {
        return new AdaptateurCodeReusine();
    }

    @Test
    @DisplayName("EXG_IMPOT_02 - Abattement minimum exact")
    void testAbattementMinimumExact() {
        ICalculateurImpot calc = createCalc();

        calc.setRevenusNet(1000);
        calc.setSituationFamiliale(SituationFamiliale.CELIBATAIRE);

        calc.calculImpotSurRevenuNet();

        assertEquals(495, calc.getAbattement());
        assertEquals(505, calc.getRevenuFiscalReference());
    }

    @Test
    @DisplayName("EXG_IMPOT_02 - Abattement de 10% exact")
    void testAbattementDixPourCentExact() {
        ICalculateurImpot calc = createCalc();

        calc.setRevenusNet(40000);
        calc.setSituationFamiliale(SituationFamiliale.CELIBATAIRE);

        calc.calculImpotSurRevenuNet();

        assertEquals(4000, calc.getAbattement());
        assertEquals(36000, calc.getRevenuFiscalReference());
    }

    @Test
    @DisplayName("EXG_IMPOT_02 - Abattement maximum exact")
    void testAbattementMaximumExact() {
        ICalculateurImpot calc = createCalc();

        calc.setRevenusNet(200000);
        calc.setSituationFamiliale(SituationFamiliale.CELIBATAIRE);

        calc.calculImpotSurRevenuNet();

        assertEquals(14171, calc.getAbattement());
        assertEquals(185829, calc.getRevenuFiscalReference());
    }

    @ParameterizedTest
    @CsvSource({
            "CELIBATAIRE, 0, 0, false, 1.0",
            "DIVORCE, 0, 0, false, 1.0",
            "MARIE, 0, 0, false, 2.0",
            "PACSE, 0, 0, false, 2.0",
            "MARIE, 3, 0, false, 4.0",
            "CELIBATAIRE, 1, 1, true, 2.5",
            "VEUF, 1, 0, false, 2.5"
    })
    @DisplayName("EXG_IMPOT_03 - Parts fiscales exactes")
    void testPartsFiscalesExactes(
            SituationFamiliale situation,
            int nbEnfants,
            int nbEnfantsHandicap,
            boolean parentIsole,
            double partsAttendues) {

        ICalculateurImpot calc = createCalc();

        calc.setSituationFamiliale(situation);
        calc.setNbEnfantsACharge(nbEnfants);
        calc.setNbEnfantsSituationHandicap(nbEnfantsHandicap);
        calc.setParentIsole(parentIsole);

        calc.calculImpotSurRevenuNet();

        assertEquals(partsAttendues, calc.getNbPartsFoyerFiscal());
    }

    @Test
    @DisplayName("EXG_IMPOT_04 - Barème progressif exact pour célibataire à 40000€")
    void testBaremeProgressifExactCelibataire40000() {
        ICalculateurImpot calc = createCalc();

        calc.setRevenusNet(40000);
        calc.setSituationFamiliale(SituationFamiliale.CELIBATAIRE);

        calc.calculImpotSurRevenuNet();

        assertEquals(36000, calc.getRevenuFiscalReference());
        assertEquals(4086, calc.getImpotAvantDecote());
        assertEquals(4086, calc.getImpotSurRevenuNet());
    }

    @Test
    @DisplayName("EXG_IMPOT_06 - Décote exacte pour célibataire à 20000€")
    void testDecoteExacteCelibataire20000() {
        ICalculateurImpot calc = createCalc();

        calc.setRevenusNet(20000);
        calc.setSituationFamiliale(SituationFamiliale.CELIBATAIRE);

        calc.calculImpotSurRevenuNet();

        assertEquals(18000, calc.getRevenuFiscalReference());
        assertEquals(738, calc.getImpotAvantDecote());
        assertEquals(539, calc.getDecote());
        assertEquals(199, calc.getImpotSurRevenuNet());
    }

    @Test
    @DisplayName("EXG_IMPOT_05/06 - Couple marié avec 3 enfants")
    void testCoupleMarieTroisEnfants() {
        ICalculateurImpot calc = createCalc();

        calc.setRevenusNet(65000);
        calc.setSituationFamiliale(SituationFamiliale.MARIE);
        calc.setNbEnfantsACharge(3);

        calc.calculImpotSurRevenuNet();

        assertEquals(6500, calc.getAbattement());
        assertEquals(58500, calc.getRevenuFiscalReference());
        assertEquals(4.0, calc.getNbPartsFoyerFiscal());
        assertEquals(1466, calc.getImpotAvantDecote());
        assertEquals(781, calc.getDecote());
        assertEquals(685, calc.getImpotSurRevenuNet());
    }

    @Test
    @DisplayName("EXG_IMPOT_07 - Contribution exceptionnelle hauts revenus exacte")
    void testContributionExceptionnelleHautsRevenus() {
        ICalculateurImpot calc = createCalc();

        /*
         * Avec 564171 € de revenu net :
         * abattement maximum = 14171 €
         * revenu fiscal de référence = 550000 €
         *
         * Contribution exceptionnelle :
         * (500000 - 250000) * 3% + (550000 - 500000) * 4%
         * = 7500 + 2000
         * = 9500 €
         */
        calc.setRevenusNet(564171);
        calc.setSituationFamiliale(SituationFamiliale.CELIBATAIRE);

        calc.calculImpotSurRevenuNet();

        assertEquals(14171, calc.getAbattement());
        assertEquals(550000, calc.getRevenuFiscalReference());
        assertEquals(224644, calc.getImpotAvantDecote());
        assertEquals(234144, calc.getImpotSurRevenuNet());
    }
    
    @Test
    @DisplayName("Simulateur réusiné - calcul complet célibataure 40000€")
    void testSimulateurReusineCalculComplet() {
    	simulateurrefactor.Simulateur simulateur =
    			new simulateurrefactor.Simulateur();
    	
    	int impot = simulateur.calculImpot(
    			40000,
    			SituationFamiliale.CELIBATAIRE,
    			0,
    			0,
    			false
    	);
    	
    	assertEquals(4086, impot);
    }

    // Cas limites
    @Test
    @DisplayName("Revenu nul")
    void testRevenuZero() {
        ICalculateurImpot calc = createCalc();

        calc.setRevenusNet(0);
        calc.setSituationFamiliale(SituationFamiliale.CELIBATAIRE);

        calc.calculImpotSurRevenuNet();

        assertEquals(495, calc.getAbattement());
        assertEquals(-495, calc.getRevenuFiscalReference());
        assertEquals(0, calc.getImpotSurRevenuNet());
    }

    // Tests négatifs (assert throws)
    @Test
    @DisplayName("Revenu négatif interdit")
    void testRevenuNegatif() {
        ICalculateurImpot calc = createCalc();

        assertThrows(IllegalArgumentException.class,
                () -> calc.setRevenusNet(-100));
    }

    @Test
    @DisplayName("Nombre enfants négatif interdit")
    void testNbEnfantsNegatif() {
        ICalculateurImpot calc = createCalc();

        assertThrows(IllegalArgumentException.class,
                () -> calc.setNbEnfantsACharge(-1));
    }

    @Test
    @DisplayName("Nombre enfants supérieur à 7 interdit")
    void testNbEnfantsTropGrand() {
        ICalculateurImpot calc = createCalc();

        assertThrows(IllegalArgumentException.class,
                () -> calc.setNbEnfantsACharge(8));
    }

    @Test
    @DisplayName("Nombre enfants handicap supérieur au nombre d'enfants interdit")
    void testNbEnfantsHandicapInvalide() {
        ICalculateurImpot calc = createCalc();

        calc.setNbEnfantsACharge(1);

        assertThrows(IllegalArgumentException.class,
                () -> calc.setNbEnfantsSituationHandicap(2));
    }

    @Test
    @DisplayName("Situation familiale obligatoire")
    void testSituationFamilialeObligatoire() {
        ICalculateurImpot calc = createCalc();

        assertThrows(IllegalArgumentException.class,
                () -> calc.setSituationFamiliale(null));
    }
}