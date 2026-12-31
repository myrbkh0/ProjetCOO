package modele;

import java.util.List;
import java.util.Random;

public interface EtatAnimal {
    Random HASARD = new Random();
    int RAYON_DANGER = 3;
    int rayon_d=3; //rayon du danger
    void jouerTour(Animal a,Carte carte, Personnage p);
    Couleur getCouleur();

    // déplacement commun aux états : l'animal va sur une case voisine libre au hasard
    default void deplacerAuHasard(Animal a, Carte carte) {
        Case ici = carte.caseDe(a);
        List<Case> libres = carte.getVoisinesLibres(ici);
        if (!libres.isEmpty()) {
            Case dest = libres.get(HASARD.nextInt(libres.size()));
            ici.setAnimal(null);
            dest.setAnimal(a);
        }
    }
}
