package modele;

public class SansPeur implements EtatAnimal{
    private final int toursRestants;

    public SansPeur(int nbTours){
        this.toursRestants = nbTours;
    }
    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        deplacerAuHasard(a, carte);

        if (toursRestants <= 1) {
            a.setEtat(Affame.getInstance());
        } else {
            a.setEtat(new SansPeur(this.toursRestants - 1));
        }
    }

    @Override
    public Couleur getCouleur() {
        return Couleur.ROUGE;
    }
}
