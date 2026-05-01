package simulateurrefactor;

import com.kerware.simulateur.SituationFamiliale;

public interface ICalculateurImpot {

    void setSituationFamiliale(SituationFamiliale sf);
    void setNbEnfantsACharge(int nbe);
    void setNbEnfantsSituationHandicap(int nbesh);
    void setParentIsole(boolean pi);
    void calculImpotSurRevenuNet();

    int getRevenuFiscalReference();
    int getAbattement();
    double getNbPartsFoyerFiscal();
    int getImpotAvantDecote();
    int getDecote();
    int getImpotSurRevenuNet();
	void setRevenusNet(int rn);
}