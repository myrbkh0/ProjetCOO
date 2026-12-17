package modele;

import java.util.List;

public interface StrategieAlimentation {
    public Case choisirNourriture(List<Case> voisines);
}
