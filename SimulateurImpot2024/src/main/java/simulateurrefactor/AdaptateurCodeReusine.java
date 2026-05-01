package simulateurrefactor;

import com.kerware.simulateur.SituationFamiliale;

public class AdaptateurCodeReusine implements ICalculateurImpot {

    private static final int NB_ENFANTS_MAX = 7;

    private final CalculateurAbattement calculateurAbattement;
    private final CalculateurParts calculateurParts;
    private final CalculateurImpot calculateurImpot;
    private final CalculateurDecote calculateurDecote;
    private final CalculateurPlafonnementQuotientFamilial calculateurPlafonnement;
    private final CalculateurContributionExceptionnelle calculateurContribution;

    private int revenu;
    private SituationFamiliale situation;
    private int nbEnfants;
    private int nbEnfantsHandicap;
    private boolean parentIsole;

    private int abattement;
    private int revenuFiscalReference;
    private double nbPartsDeclarants;
    private double nbPartsFoyerFiscal;
    private int impotAvantDecote;
    private int decote;
    private int impotSurRevenuNet;

    public AdaptateurCodeReusine() {
        this.calculateurAbattement = new CalculateurAbattement();
        this.calculateurParts = new CalculateurParts();
        this.calculateurImpot = new CalculateurImpot();
        this.calculateurDecote = new CalculateurDecote();
        this.calculateurPlafonnement =
                new CalculateurPlafonnementQuotientFamilial();
        this.calculateurContribution =
                new CalculateurContributionExceptionnelle();

        this.situation = SituationFamiliale.CELIBATAIRE;
    }

    @Override
    public void setRevenusNet(int rn) {
        if (rn < 0) {
            throw new IllegalArgumentException("Revenu négatif interdit");
        }

        this.revenu = rn;
    }

    @Override
    public void setSituationFamiliale(SituationFamiliale sf) {
        if (sf == null) {
            throw new IllegalArgumentException("Situation familiale obligatoire");
        }

        this.situation = sf;
    }

    @Override
    public void setNbEnfantsACharge(int nbe) {
        if (nbe < 0 || nbe > NB_ENFANTS_MAX) {
            throw new IllegalArgumentException("Nombre d'enfants invalide");
        }

        this.nbEnfants = nbe;

        if (nbEnfantsHandicap > nbEnfants) {
            throw new IllegalArgumentException(
                    "Nombre d'enfants handicap invalide"
            );
        }
    }

    @Override
    public void setNbEnfantsSituationHandicap(int nbesh) {
        if (nbesh < 0 || nbesh > nbEnfants) {
            throw new IllegalArgumentException(
                    "Nombre d'enfants handicap invalide"
            );
        }

        this.nbEnfantsHandicap = nbesh;
    }

    @Override
    public void setParentIsole(boolean pi) {
        this.parentIsole = pi;
    }

    @Override
    public void calculImpotSurRevenuNet() {
        abattement = calculateurAbattement.calcul(revenu);
        revenuFiscalReference = revenu - abattement;

        nbPartsDeclarants = calculateurParts.calculPartsDeclarants(
                situation,
                nbEnfants
        );

        nbPartsFoyerFiscal = calculateurParts.calcul(
                situation,
                nbEnfants,
                nbEnfantsHandicap,
                parentIsole
        );

        int impotDeclarantsSeuls = calculateurImpot.calculTotal(
                revenuFiscalReference,
                nbPartsDeclarants
        );

        int impotFoyerComplet = calculateurImpot.calculTotal(
                revenuFiscalReference,
                nbPartsFoyerFiscal
        );

        impotAvantDecote = calculateurPlafonnement.appliquerPlafonnement(
                impotDeclarantsSeuls,
                impotFoyerComplet,
                nbPartsDeclarants,
                nbPartsFoyerFiscal
        );

        decote = calculateurDecote.calcul(
                impotAvantDecote,
                nbPartsDeclarants
        );

        int contributionExceptionnelle = calculateurContribution.calcul(
                revenuFiscalReference,
                nbPartsDeclarants
        );

        impotSurRevenuNet = impotAvantDecote - decote
                + contributionExceptionnelle;

        if (impotSurRevenuNet < 0) {
            impotSurRevenuNet = 0;

        }
    }

    @Override
    public int getRevenuFiscalReference() {
        return revenuFiscalReference;
    }

    @Override
    public int getAbattement() {
        return abattement;
    }

    @Override
    public double getNbPartsFoyerFiscal() {
        return nbPartsFoyerFiscal;
    }

    @Override
    public int getImpotAvantDecote() {
        return impotAvantDecote;
    }

    @Override
    public int getDecote() {
        return decote;
    }

    @Override
    public int getImpotSurRevenuNet() {
        return impotSurRevenuNet;
    }
}