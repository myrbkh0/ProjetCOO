package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Junkie implements EtatAnimal {
    private static final Random hasard = new Random();
    private final int toursRestants;

    public Junkie(int toursRestants) {
        this.toursRestants = toursRestants;
    }

    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        for (int i = 0; i < 2; i++) {
            Case ici = carte.caseDe(a);
            List<Case> libres = new ArrayList<>();
            for (Case c : carte.getVoisines(ici)) {
                if (c.estLibre()) {
                    libres.add(c);
                }
            }
            if (libres.isEmpty()) {
                break;
            }
            Case dest = libres.get(hasard.nextInt(libres.size()));
            ici.setAnimal(null);
            dest.setAnimal(a);
        }

        if (toursRestants <= 1) {
            a.setEtat(Affame.getInstance());
        } else {
            a.setEtat(new Junkie(toursRestants - 1));
        }
    }

    /*@Override
    public Couleur getCouleur() {
        return Couleur.ROUGE;
    }*/
}