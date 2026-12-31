package modele;

import java.util.List;

public class Affame implements EtatAnimal {
    private static Affame instance;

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

        deplacerAuHasard(a, carte);
    }

    @Override
    public Couleur getCouleur(){
        return Couleur.NOIR;
    }
}
