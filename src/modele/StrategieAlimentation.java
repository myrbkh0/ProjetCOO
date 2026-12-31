package modele;

import java.util.List;

public interface StrategieAlimentation {
    Case choisirNourriture(List<Case> voisines);
    Case choisirRefuge(List<Case> cases);
    boolean mangeAvantDeFuir();
    boolean vaDansLaPoche();
}
