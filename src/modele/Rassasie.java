package modele;

public class Rassasie implements EtatAnimal {

    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {

    }

    @Override
    public String getCouleur() {
        return "\u001B[34m";
    }
}
