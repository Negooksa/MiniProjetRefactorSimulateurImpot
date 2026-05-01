package simulateurrefactor;

public class CalculateurImpot {

    public double calculParPart(double revenuParPart) {
        double impot = 0;

        impot += calculTranche(
                revenuParPart,
                ConstantesFiscales.TRANCHE_1,
                ConstantesFiscales.TRANCHE_2,
                ConstantesFiscales.TAUX_1
        );

        impot += calculTranche(
                revenuParPart,
                ConstantesFiscales.TRANCHE_2,
                ConstantesFiscales.TRANCHE_3,
                ConstantesFiscales.TAUX_2
        );

        impot += calculTranche(
                revenuParPart,
                ConstantesFiscales.TRANCHE_3,
                ConstantesFiscales.TRANCHE_4,
                ConstantesFiscales.TAUX_3
        );

        impot += calculTrancheSuperieure(
                revenuParPart,
                ConstantesFiscales.TRANCHE_4,
                ConstantesFiscales.TAUX_4
        );

        return impot;
    }

    public int calculTotal(int revenuFiscal, double parts) {
        if (parts <= 0) {
            throw new IllegalArgumentException("Le nombre de parts doit être positif");
        }

        double revenuParPart = revenuFiscal / parts;
        double impot = calculParPart(revenuParPart) * parts;

        return (int) Math.round(impot);
    }

    private double calculTranche(
            double revenu,
            int borneBasse,
            int borneHaute,
            double taux) {

        if (revenu <= borneBasse) {
            return 0;
        }

        return (Math.min(revenu, borneHaute) - borneBasse) * taux;
    }

    private double calculTrancheSuperieure(
            double revenu,
            int borneBasse,
            double taux) {

        if (revenu <= borneBasse) {
            return 0;
        }

        return (revenu - borneBasse) * taux;
    }
}