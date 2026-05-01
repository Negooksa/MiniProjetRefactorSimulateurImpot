package simulateurrefactor;

public class CalculateurAbattement {

    public int calcul(int revenu) {
        double abattement = revenu * ConstantesFiscales.TAUX_ABATTEMENT;

        if (abattement < ConstantesFiscales.ABATTEMENT_MIN) {
            return ConstantesFiscales.ABATTEMENT_MIN;
        }

        if (abattement > ConstantesFiscales.ABATTEMENT_MAX) {
            return ConstantesFiscales.ABATTEMENT_MAX;
        }

        return (int) Math.round(abattement);
    }
}