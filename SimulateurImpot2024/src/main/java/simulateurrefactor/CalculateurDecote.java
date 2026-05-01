package simulateurrefactor;

public class CalculateurDecote {

    public int calcul(int impotAvantDecote, double partsDeclarants) {
        double decote = 0;

        if (partsDeclarants == 1.0
                && impotAvantDecote < ConstantesFiscales.SEUIL_DECOTE_SEUL) {

            decote = ConstantesFiscales.DECOTE_MAX_SEUL
                    - impotAvantDecote * ConstantesFiscales.TAUX_DECOTE;
        }

        if (partsDeclarants == 2.0
                && impotAvantDecote < ConstantesFiscales.SEUIL_DECOTE_COUPLE) {

            decote = ConstantesFiscales.DECOTE_MAX_COUPLE
                    - impotAvantDecote * ConstantesFiscales.TAUX_DECOTE;
        }

        int decoteArrondie = (int) Math.round(decote);

        if (decoteArrondie > impotAvantDecote) {
            return impotAvantDecote;
        }

        return Math.max(decoteArrondie, 0);
    }
}