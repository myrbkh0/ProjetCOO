package modele;

import java.util.List;

public class StrategieSinge implements StrategieAlimentation {
    @Override
    public Case choisirNourriture(List<Case> voisines) {
        for (Case c : voisines) {
            if (c.getObjet() instanceof Banane) {
                return c;
            }
        }
        for (Case c : voisines) {
            if (c.getObjet() instanceof Champignon) {
                return c;
            }
        }
        return null;
    }
}
