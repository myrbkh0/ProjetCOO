package modele;

public class Rassasie implements EtatAnimal {
    private static Rassasie instance;

    private Rassasie(){}

    public static Rassasie getInstance() {
        if (instance==null) instance = new Rassasie();
        return instance;
    }

    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        deplacerAuHasard(a, carte);

        a.passerUnTourRassasie();
    }

    @Override
    public Couleur getCouleur() {
        return Couleur.BLEU;
    }
}
