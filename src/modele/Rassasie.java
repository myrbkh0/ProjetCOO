package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Rassasie implements EtatAnimal {
    private static Rassasie instance;
    private static final Random hasard = new Random();

    private Rassasie(){};

    public static Rassasie getInstance() {
        if (instance==null) instance = new Rassasie();
        return instance;
    }

    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        Case ici = carte.caseDe(a);

        List<Case> libres = new ArrayList<>();
        for (Case c : carte.getVoisines(ici)) {
            if (c.estLibre()) {
                libres.add(c);
            }
        }
        if (!libres.isEmpty()) {
            Case dest = libres.get(hasard.nextInt(libres.size()));
            ici.setAnimal(null);
            dest.setAnimal(a);
        }

        a.passerUnTourRassasie();
    }

    @Override
    public Couleur getCouleur() {
        return Couleur.BLEU;
    }
}
