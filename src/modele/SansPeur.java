package modele;

import java.util.List;
import java.util.Random;

public class SansPeur implements EtatAnimal{
    private static final Random hasard = new Random();
    private final int toursRestants;

    public SansPeur(int nbTours){
        this.toursRestants = nbTours;
    }
    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        Case ici = carte.caseDe(a);
        List<Case> libres = carte.getVoisinesLibres(ici);
        if(!libres.isEmpty()) {
            Case dest = libres.get(hasard.nextInt(libres.size()));
            ici.setAnimal(null);
            dest.setAnimal(a);
        }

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
