package simulateurrefactor;

public class CalculateurContributionExceptionnelle {

    public int calcul(int revenuFiscalReference, double partsDeclarants) {
        if (partsDeclarants == 1.0) {
            return calculPersonneSeule(revenuFiscalReference);
        }

        return calculCouple(revenuFiscalReference);
    }

    private int calculPersonneSeule(int revenuFiscalReference) {
        double contribution = 0;

        contribution += calculTranche(
                revenuFiscalReference,
                ConstantesFiscales.SEUIL_CEHR_SEUL_TAUX_3,
                ConstantesFiscales.SEUIL_CEHR_SEUL_TAUX_4,
                ConstantesFiscales.TAUX_CEHR_3
        );

        contribution += calculTrancheSuperieure(
                revenuFiscalReference,
                ConstantesFiscales.SEUIL_CEHR_SEUL_TAUX_4,
                ConstantesFiscales.TAUX_CEHR_4
        );

        return (int) Math.round(contribution);
    }

    private int calculCouple(int revenuFiscalReference) {
        double contribution = 0;

        contribution += calculTranche(
                revenuFiscalReference,
                ConstantesFiscales.SEUIL_CEHR_COUPLE_TAUX_3,
                ConstantesFiscales.SEUIL_CEHR_COUPLE_TAUX_4,
                ConstantesFiscales.TAUX_CEHR_3
        );

        contribution += calculTrancheSuperieure(
                revenuFiscalReference,
                ConstantesFiscales.SEUIL_CEHR_COUPLE_TAUX_4,
                ConstantesFiscales.TAUX_CEHR_4
        );

        return (int) Math.round(contribution);
    }

    private double calculTranche(
            int revenu,
            int borneBasse,
            int borneHaute,
            double taux) {

        if (revenu <= borneBasse) {
            return 0;
        }

        return (Math.min(revenu, borneHaute) - borneBasse) * taux;
    }

    private double calculTrancheSuperieure(
            int revenu,
            int borneBasse,
            double taux) {

        if (revenu <= borneBasse) {
            return 0;
        }

        return (revenu - borneBasse) * taux;
    }
}