package modele;

public class Junkie implements EtatAnimal {
    private final int toursRestants;

    public Junkie(int toursRestants) {
        this.toursRestants = toursRestants;
    }

    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        for (int i = 0; i < 2; i++) {
            deplacerAuHasard(a, carte);
        }

        if (toursRestants <= 1) {
            a.setEtat(Affame.getInstance());
        } else {
            a.setEtat(new Junkie(toursRestants - 1));
        }
    }

    @Override
    public Couleur getCouleur() {
        return Couleur.ROUGE;
    }
}