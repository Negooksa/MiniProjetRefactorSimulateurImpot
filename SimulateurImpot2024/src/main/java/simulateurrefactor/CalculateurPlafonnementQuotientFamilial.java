package simulateurrefactor;

public class CalculateurPlafonnementQuotientFamilial {

    public int appliquerPlafonnement(
            int impotDeclarantsSeuls,
            int impotFoyerComplet,
            double partsDeclarants,
            double partsFoyer) {

        double partsSupplementaires = partsFoyer - partsDeclarants;

        if (partsSupplementaires <= 0) {
            return impotFoyerComplet;
        }

        double gainImpot = impotDeclarantsSeuls - impotFoyerComplet;
        double plafond = partsSupplementaires
                / 0.5
                * ConstantesFiscales.PLAFOND_DEMI_PART;

        if (gainImpot > plafond) {
            return (int) Math.round(impotDeclarantsSeuls - plafond);
        }

        return impotFoyerComplet;
    }
}