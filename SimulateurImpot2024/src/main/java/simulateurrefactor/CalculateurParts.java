package simulateurrefactor;

import com.kerware.simulateur.SituationFamiliale;

public class CalculateurParts {

    public double calcul(
            SituationFamiliale situation,
            int nbEnfants,
            int nbEnfantsHandicap,
            boolean parentIsole) {

        if (situation == null) {
            throw new IllegalArgumentException("La situation familiale est obligatoire");
        }

        double parts = calculPartsDeclarants(situation, nbEnfants);

        parts += calculPartsEnfants(nbEnfants);
        parts += nbEnfantsHandicap * 0.5;

        if (parentIsole && nbEnfants > 0) {
            parts += 0.5;
        }

        return parts;
    }

    public double calculPartsDeclarants(
            SituationFamiliale situation,
            int nbEnfants) {

        if (situation == null) {
            throw new IllegalArgumentException("La situation familiale est obligatoire");
        }

        return switch (situation) {
            case CELIBATAIRE, DIVORCE -> 1.0;
            case MARIE, PACSE -> 2.0;
            case VEUF -> nbEnfants > 0 ? 2.0 : 1.0;
        };
    }

    private double calculPartsEnfants(int nbEnfants) {
        double parts = 0;

        for (int i = 1; i <= nbEnfants; i++) {
            if (i <= 2) {
                parts += 0.5;
            } else {
                parts += 1.0;
            }
        }

        return parts;
    }
}