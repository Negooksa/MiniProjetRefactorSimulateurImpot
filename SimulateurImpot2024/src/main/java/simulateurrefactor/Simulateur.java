package simulateurrefactor;

import com.kerware.simulateur.SituationFamiliale;

public class Simulateur {

    private final CalculateurAbattement calculateurAbattement;
    private final CalculateurParts calculateurParts;
    private final CalculateurImpot calculateurImpot;
    private final CalculateurDecote calculateurDecote;
    private final CalculateurPlafonnementQuotientFamilial calculateurPlafonnement;
    private final CalculateurContributionExceptionnelle calculateurContribution;

    public Simulateur() {
        this.calculateurAbattement = new CalculateurAbattement();
        this.calculateurParts = new CalculateurParts();
        this.calculateurImpot = new CalculateurImpot();
        this.calculateurDecote = new CalculateurDecote();
        this.calculateurPlafonnement =
                new CalculateurPlafonnementQuotientFamilial();
        this.calculateurContribution =
                new CalculateurContributionExceptionnelle();
    }

    public int calculImpot(
            int revenu,
            SituationFamiliale situation,
            int nbEnfants,
            int nbHandicap,
            boolean parentIsole) {

        int abattement = calculateurAbattement.calcul(revenu);
        int revenuFiscal = revenu - abattement;

        double partsDeclarants = calculateurParts.calculPartsDeclarants(
                situation,
                nbEnfants
        );

        double partsFoyer = calculateurParts.calcul(
                situation,
                nbEnfants,
                nbHandicap,
                parentIsole
        );

        int impotDeclarantsSeuls = calculateurImpot.calculTotal(
                revenuFiscal,
                partsDeclarants
        );

        int impotFoyerComplet = calculateurImpot.calculTotal(
                revenuFiscal,
                partsFoyer
        );

        int impotAvantDecote = calculateurPlafonnement.appliquerPlafonnement(
                impotDeclarantsSeuls,
                impotFoyerComplet,
                partsDeclarants,
                partsFoyer
        );

        int decote = calculateurDecote.calcul(
                impotAvantDecote,
                partsDeclarants
        );

        int contributionExceptionnelle = calculateurContribution.calcul(
                revenuFiscal,
                partsDeclarants
        );

        int impotFinal = impotAvantDecote - decote + contributionExceptionnelle;

        return Math.max(impotFinal, 0);
    }
}