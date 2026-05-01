package simulateurrefactor;

import com.kerware.simulateur.*;

public class AdaptateurCodeHerite implements ICalculateurImpot {

    private final com.kerware.simulateur.Simulateur simulateur = new com.kerware.simulateur.Simulateur();

    private int revenu;
    private SituationFamiliale situation;
    private int nbEnfants;
    private int nbEnfantsHandicap;
    private boolean parentIsole;

    private long dernierImpot;

    @Override
    public void setRevenusNet(int rn) {
        if (rn < 0) {
            throw new IllegalArgumentException("Revenu négatif interdit");
        }
        this.revenu = rn;
    }

    @Override
    public void setSituationFamiliale(SituationFamiliale sf) {
        this.situation = sf;
    }

    @Override
    public void setNbEnfantsACharge(int nbe) {
        if (nbe < 0 || nbe > 7) {
            throw new IllegalArgumentException("Nombre d'enfants invalide");
        }
        this.nbEnfants = nbe;
    }

    @Override
    public void setNbEnfantsSituationHandicap(int nbesh) {
        if (nbesh < 0 || nbesh > nbEnfants) {
            throw new IllegalArgumentException("Nb enfants handicap invalide");
        }
        this.nbEnfantsHandicap = nbesh;
    }

    @Override
    public void setParentIsole(boolean pi) {
        this.parentIsole = pi;
    }

    @Override
    public void calculImpotSurRevenuNet() {
        dernierImpot = simulateur.calculImpot(
                revenu,
                situation,
                nbEnfants,
                nbEnfantsHandicap,
                parentIsole
        );
    }

    @Override
    public int getRevenuFiscalReference() {
        return simulateur.getRevenuFiscalReference();
    }

    @Override
    public int getAbattement() {
        return simulateur.getAbattement();
    }

    @Override
    public double getNbPartsFoyerFiscal() {
        return simulateur.getNbPartsFoyerFiscal();
    }

    @Override
    public int getImpotAvantDecote() {
        return simulateur.getImpotAvantDecote();
    }

    @Override
    public int getDecote() {
        return simulateur.getDecote();
    }

    @Override
    public int getImpotSurRevenuNet() {
        return simulateur.getImpotSurRevenuNet();
    }

}