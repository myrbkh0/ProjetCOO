package modele;

public class Effraye implements EtatAnimal {
    private final int tour; //les tours restants
    private final EtatAnimal etatP;

    public Effraye(int tour, EtatAnimal etatP) {
        this.tour = tour;
        this.etatP = etatP;
    }

    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        if (tour<= 1) {
            a.setEtat(etatP);
        } else {
            a.setEtat(new Effraye(tour- 1, etatP));
        }
    }

    @Override
    public Couleur getCouleur() {
        return etatP.getCouleur();
    }
}