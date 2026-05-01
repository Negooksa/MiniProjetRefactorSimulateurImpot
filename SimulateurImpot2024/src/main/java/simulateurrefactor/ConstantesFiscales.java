package simulateurrefactor;

public final class ConstantesFiscales {

    public static final double TAUX_ABATTEMENT = 0.10;
    public static final int ABATTEMENT_MIN = 495;
    public static final int ABATTEMENT_MAX = 14171;

    public static final int TRANCHE_1 = 11294;
    public static final int TRANCHE_2 = 28797;
    public static final int TRANCHE_3 = 82341;
    public static final int TRANCHE_4 = 177106;

    public static final double TAUX_1 = 0.11;
    public static final double TAUX_2 = 0.30;
    public static final double TAUX_3 = 0.41;
    public static final double TAUX_4 = 0.45;

    public static final int PLAFOND_DEMI_PART = 1759;

    public static final int SEUIL_DECOTE_SEUL = 1929;
    public static final int SEUIL_DECOTE_COUPLE = 3191;
    public static final int DECOTE_MAX_SEUL = 873;
    public static final int DECOTE_MAX_COUPLE = 1444;
    public static final double TAUX_DECOTE = 0.4525;

    public static final int SEUIL_CEHR_SEUL_TAUX_3 = 250000;
    public static final int SEUIL_CEHR_SEUL_TAUX_4 = 500000;

    public static final int SEUIL_CEHR_COUPLE_TAUX_3 = 500000;
    public static final int SEUIL_CEHR_COUPLE_TAUX_4 = 1000000;

    public static final double TAUX_CEHR_3 = 0.03;
    public static final double TAUX_CEHR_4 = 0.04;

    private ConstantesFiscales() {
    }
}