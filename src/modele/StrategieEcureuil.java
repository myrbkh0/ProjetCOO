package modele;

import java.util.List;

public class StrategieEcureuil implements StrategieAlimentation {
    @Override
    public Case choisirNourriture(List<Case> voisines) {
        for (Case c : voisines) {
            if (c.getObjet() instanceof Gland) {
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
    @Override
    public Case choisirRefuge(List<Case> cases) {
        for (Case c : cases) {
            if (c.getDecor() instanceof Arbre && c.estRefuge() && c.getPredateur() == null) {  //arbre et pas de prédateur dessus(hibou peut aller dans arbre)
                return c;
            }
        }
        for (Case c : cases) {
            if (c.getDecor() instanceof Buisson && c.estRefuge() && c.getPredateur() == null) {
                return c;
            }
        }
        return null;
    }

    @Override
    public boolean mangeAvantDeFuir() {
        return true;
    }

    @Override
    public boolean vaDansLaPoche() {
        return true;
    }
}
