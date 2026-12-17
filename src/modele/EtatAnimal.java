package modele;

import java.util.List;

public interface EtatAnimal {
    public void jouerTour(Animal a,Carte carte, Personnage p);
    public Couleur getCouleur();
}
