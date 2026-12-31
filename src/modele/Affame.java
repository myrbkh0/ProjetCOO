package modele;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Affame implements EtatAnimal {
    private static Affame instance;
    private static final Random hasard = new Random();

    private Affame(){}

    public static Affame getInstance(){
        if (instance == null) instance = new Affame();
        return instance;
    }

    @Override
    public void jouerTour(Animal a, Carte carte, Personnage p) {
        Case ici = carte.caseDe(a);
        List<Case> voisines = carte.getVoisines(ici);

        Case cible = a.getStrategie().choisirNourriture(voisines);
        if (cible != null) {
            Nourriture n = (Nourriture) cible.getObjet();
            cible.setObjet(null);
            ici.setAnimal(null);
            cible.setAnimal(a);
            boolean proche = carte.getVoisines(cible).contains(carte.caseDuPersonnage());
            a.manger(n, proche);
            return;
        }

        List<Case> libres = new ArrayList<>();
        for (Case c : voisines) {
            if (c.estLibre()) {
                libres.add(c);
            }
        }
        if (!libres.isEmpty()) {
            Case dest = libres.get(hasard.nextInt(libres.size()));
            ici.setAnimal(null);
            dest.setAnimal(a);
        }
    }

    @Override
    public Couleur getCouleur(){
        return Couleur.NOIR;
    }
}
